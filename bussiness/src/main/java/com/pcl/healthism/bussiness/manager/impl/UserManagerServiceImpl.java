package com.pcl.healthism.bussiness.manager.impl;

import com.google.common.base.Strings;
import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.event.EventPublisher;
import com.pcl.healthism.bussiness.common.event.UserFoodMessage;
import com.pcl.healthism.bussiness.manager.security.Manager;
import com.pcl.healthism.bussiness.manager.security.ManagerContext;
import com.pcl.healthism.bussiness.common.tools.DateTool;
import com.pcl.healthism.bussiness.common.tools.StringTool;
import com.pcl.healthism.bussiness.food.FoodInfo;
import com.pcl.healthism.bussiness.manager.UserManagerService;
import com.pcl.healthism.bussiness.manager.dto.*;
import com.pcl.healthism.bussiness.userhealth.entity.InterventionPrograms;
import com.pcl.healthism.bussiness.userhealth.entity.Physique;
import com.pcl.healthism.bussiness.common.entity.Sex;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserService;
import com.pcl.healthism.dao.jdbc.FoodLogJdbc;
import com.pcl.healthism.dao.mapper.*;
import com.pcl.healthism.dao.po.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserManagerServiceImpl implements UserManagerService {

    private final UserMessageMapper messageMapper;
    private final ManagerMessageMapper managerMessageMapper;
    private final FoodEatenLogMapper eatenLogMapper;
    private final FoodInfo foodInfo;
    private final UserHealthInfoMapper healthInfoMapper;
    private final FoodLogJdbc foodLogJdbc;
    private final UserReportMappper reportMappper;
    private final RobotConfig robotConfig;
    private final WxUserService wxUserService;

    private final static DateTimeFormatter YYYY_MM_FROMAT = DateTimeFormatter.ofPattern("yyyy-MM");
    private final static DateTimeFormatter YYYYMMDD_FROMAT = DateTimeFormatter.ofPattern("yyyyMMdd");
    private final static DateTimeFormatter YMDHMS = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private final String DATA_PATH = "/data/static/";

    @Override
    public UserList getUsers() {
        String managerId = ManagerContext.getManager();
        if (managerId.equals(Manager.DEVELOP.getName())) {
            return innerGetUsers();
        } else if (managerId.equals(Manager.DOCTOR.getName())) {
            return innerGetManagerUsers(managerId);
        }
        return new UserList();
    }

    private UserList innerGetManagerUsers(String managerId) {
        List<UserMessageStatisticPO> statisticPOS = messageMapper.statisticDoctor();
        UserList userList = new UserList();
        for (UserMessageStatisticPO item : statisticPOS) {
            WxUser wxUser = wxUserService.get(item.getUserId());
            userList.addUser(item.getUserId(),
                    !wxUser.emptyUser() ? wxUser.getNickname() : item.getUserMobile(),
                    item.getCount(),
                    !wxUser.emptyUser() ?wxUser.getHeadImgUrl() : "");
        }
        return userList;
    }

    private UserList innerGetUsers() {
        List<UserMessageStatisticPO> statisticPOS = messageMapper.statistic();
        UserList userList = new UserList();
        for (UserMessageStatisticPO item : statisticPOS) {
            WxUser wxUser = wxUserService.get(item.getUserId());
            if (wxUser != WxUser.NULL) {
                userList.addUser(item.getUserId(),
                        !wxUser.emptyUser() ? wxUser.getNickname() : item.getUserMobile(),
                        item.getCount(),
                        !wxUser.emptyUser() ? wxUser.getHeadImgUrl() : "");
            }
        }
        return userList;
    }

    @Override
    public UserMessage getUserMessage(UserMessageRequest request) {
        //if( ManagerContext.getManager().equals(Manager.DEVELOP.getName())) {
            return innerGetUserMessage(request);
//        } else {
//            return getDoctorSuggests(request);
//        }
    }

    private UserMessage getDoctorSuggests(UserMessageRequest request) {
        int  days = request.getPage() * request.getPageNum();
        long start = DateTool.startMilsOfDay(-days);
        long end = System.currentTimeMillis();

        UserMessage userMessage = new UserMessage();

        //用户发的消息
        List<UserMessagePO> messagePOS = messageMapper.query(request.getUserId(), start, end);
        messagePOS.forEach(m -> userMessage.addMessage(m.getUserId(), m.getType(), m.getText(),
                m.getUrl(), m.getAddTimestampMils(), m.getId(), m.getHasReplied() == 1));

        //管理员回复的消息
        List<ManagerMessagePO> managerMessagePOS = managerMessageMapper.query(ManagerContext.getManager(), request.getUserId(), start, end);
        managerMessagePOS.forEach(m -> userMessage.addMessage(m.getManagerId(), 1, m.getText(), "", m.getAddTimestampMils(), m.getId(), true));

        userMessage.sort();
        return userMessage;
    }

    @Override
    public String editRecord(FoodRecord record) {
        if (!ManagerContext.getManager().equals(Manager.DEVELOP.getName())) {
            return "failed";
        }

        UserMessagePO messagePO = messageMapper.queryOne(record.getMessageId());
        if (messagePO == null) {
            return "failed because of message not exist, messageId" + record.getMessageId();
        } else if(foodInfo.get(record.getFoodName()) == null) {
            return record.getFoodName() + "营养成分不存在";
        }
        if (record.getWeight() == 0) {
            return "食物重量信息未填写";
        }
        LocalDateTime time ;
        if (!Strings.isNullOrEmpty(record.getDateTime())) {
            time = LocalDateTime.parse(record.getDateTime(), YMDHMS);
        } else {
            time = LocalDateTime.now();
        }

        //新增食物记录
        FoodEatenLogPO eatenLogPO = new FoodEatenLogPO();
        eatenLogPO.setMessageId(messagePO.getId());
        eatenLogPO.setUserId(messagePO.getUserId());
        eatenLogPO.setLogType(messagePO.getType());
        eatenLogPO.setLogTimestamp(time.atZone(ZoneId.systemDefault()).toEpochSecond() * 1000L);
        eatenLogPO.setLogContent(messagePO.getText());
        eatenLogPO.setLongitude(messagePO.getLongitude());
        eatenLogPO.setLatitude(messagePO.getLatitude());
        eatenLogPO.setUserMobile(messagePO.getUserMobile());
        eatenLogPO.setFoodUrl(messagePO.getUrl());
        eatenLogPO.setWeight(record.getWeight());
        eatenLogPO.setFoodName(record.getFoodName());
        eatenLogPO.setPreferenceStar(record.getStar());
        eatenLogPO.setDescFoodUrl(messagePO.getUrl());
        eatenLogMapper.insert(eatenLogPO);

        messagePO.setHasReplied(1);
        messagePO.setModTimestampMils(System.currentTimeMillis());
        messageMapper.update(messagePO);
        //给用户推送消息 TODO 关闭，暂时不给用户退消息
        //EventPublisher.publish(new UserFoodMessage(this,eatenLogPO.getUserId(), "", Collections.singletonList(eatenLogPO)));

        return "success";
    }

    @Override
    public String replyUser(ManagerReply reply) {
        ManagerMessagePO messagePO = new ManagerMessagePO();
        messagePO.setUserId(reply.getUserId());
        messagePO.setManagerId(ManagerContext.getManager());
        messagePO.setText(reply.getText());
        messagePO.setAddTimestampMils(System.currentTimeMillis());
        messagePO.setModTimestampMils(System.currentTimeMillis());
        managerMessageMapper.insert(messagePO);


        //doctor角色才发给用户 发送给用户
        if (ManagerContext.getManager().equals(Manager.DOCTOR.getName())) {
            EventPublisher.publish(new UserFoodMessage(this, reply.getUserId(), reply.getText(), Collections.emptyList()));
        }
        return "success";
    }

    @Override
    public Object userHealthSummary(String userId) {
        UserSummary summary = new UserSummary();
        LocalDate localDate = LocalDate.now().minusDays(6);
        int start = Integer.valueOf(localDate.format(YYYYMMDD_FROMAT));
        int end = 0;
        //添加日报
        for (int i = 0; i < 7; i++) {
            int date = Integer.valueOf(localDate.format(YYYYMMDD_FROMAT));
            List<UserReportPO> reportPOS = reportMappper.queryDailyReport(userId, date);
            reportPOS.forEach(r -> {
                summary.addItem(date + "", r.getReportUrl());
            });
            localDate = localDate.plusDays(1);
            end = date;
        }
        //添加周报
        List<UserReportPO> reportPOS = reportMappper.queryWeekReport(userId, start, end);
        if (!reportPOS.isEmpty()) {
            summary.addItem("最近周报", reportPOS.get(0).getReportUrl());
        }
        return summary;
    }

    private String formatUrl(String  filePath) {
        String fileName = filePath.substring(filePath.lastIndexOf("/")+1);
        return robotConfig.getDomain() + "/hospital/static/pdf/" + fileName;
    }

    @Override
    public PersonInfo personInfo(String userId) {
        UserHealthInfoPO userHealthInfoPO = healthInfoMapper.query(userId);
        if (userHealthInfoPO == null) {
            return null;
        }
        LocalDateTime birthDate = DateTool.fromSecs(userHealthInfoPO.getBirthTimestampSecs());
        return new PersonInfo(
                Integer.toString(userHealthInfoPO.getHeight()),
                Double.toString(userHealthInfoPO.getWeight()),
                Sex.from(userHealthInfoPO.getSex()).getDesc(),
                Double.toString(userHealthInfoPO.getBloodGlucose()),
                Physique.from(userHealthInfoPO.getPhysiqueId()).getDesc(),
                StringTool.splitTo(userHealthInfoPO.getInterventionPrograms(), ",").stream()
                        .map(InterventionPrograms::from)
                        .map(InterventionPrograms::getDesc)
                        .collect(Collectors.toList()),
                 birthDate.format(YYYY_MM_FROMAT)
                );
    }

    @Override
    public Object allFoodLogs() {
        return foodLogJdbc.queryAll();
    }

    @Override
    public Object allHealthInfo() {
        return foodLogJdbc.queryUserAll();
    }

    @Override
    public UserEatenLog getUserEatenLog(EatenLogRequest request) {
        int  days = request.getPage() * request.getPageNum();
        long begin = DateTool.startMilsOfDay(-days);
        long end = System.currentTimeMillis();
        UserEatenLog userEatenLog = new UserEatenLog();

        List<FoodEatenLogPO> eatenLogPOS = eatenLogMapper.queryWithGps(
                request.getUserId(),
                begin,
                end,
                null,
                null,
                null);
         eatenLogPOS.forEach(m -> userEatenLog.addMessage(m.getUserId(), m.getLogType(),m.getLogTimestamp(), m.getMessageId(),
                            true,m.getLogId(), m.getFoodName(),m.getWeight(),m.getPreferenceStar()));
        userEatenLog.sort();
        return userEatenLog;
    }

    @Override
    public String deleteEatenLog(DelEatenLogRequest request) {
        int logId = request.getLogId();
        eatenLogMapper.delete(logId);
        return "success";
    }

    private UserMessage innerGetUserMessage(UserMessageRequest request) {
        int  days = request.getPage() * request.getPageNum();
        long start = DateTool.startMilsOfDay(-days);
        long end = System.currentTimeMillis();

        UserMessage userMessage = new UserMessage();

        //用户发的消息
        List<UserMessagePO> messagePOS = messageMapper.query(request.getUserId(), start, end);
        messagePOS.forEach(m -> userMessage.addMessage(m.getUserId(), m.getType(), m.getText(),
                m.getUrl(), m.getAddTimestampMils(), m.getId(), m.getHasReplied() == 1));
        //管理员回复的消息
        List<ManagerMessagePO> managerMessagePOS = managerMessageMapper.query(ManagerContext.getManager(), request.getUserId(), start, end);
        managerMessagePOS.forEach(m -> userMessage.addMessage(m.getManagerId(), 1, m.getText(), "", m.getAddTimestampMils(), m.getId(), true));

        //按时间戳顺序重排数据
        userMessage.sort();
        return userMessage;
    }

    private String urlFormat(String url) {
        int index = url.indexOf(DATA_PATH);
        if (index < 0) {
            return "";
        }
        return robotConfig.getDomain() + "/hospital/static/" + url.substring(index + DATA_PATH.length());
    }

    @Override
    public String postOneMessageToUser(String userId) {
        List<ManagerMessagePO> pos = managerMessageMapper.queryPosted("manager", userId, 0);
        if (pos.isEmpty()) {
            return null;
        }
        ManagerMessagePO po = pos.get(0);
        po.setPosted(1);
        managerMessageMapper.update(po);
        return po.getText();
    }
}
