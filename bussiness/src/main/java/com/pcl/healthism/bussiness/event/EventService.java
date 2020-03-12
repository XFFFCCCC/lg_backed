package com.pcl.healthism.bussiness.event;

import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserService;
import com.pcl.healthism.dao.mapper.EventLogMapper;
import com.pcl.healthism.dao.po.EventLogPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class EventService {

    private final EventLogMapper mapper;
    private final WxUserService userService;

    public String add(EventRecordRequest request) {
        WxUser user = userService.get(request.getOpenId());
        final long now = System.currentTimeMillis();
        if (user != WxUser.NULL && request.getActivitys() != null) {
            request.getActivitys().forEach(e -> {
                EventLogPO item = new EventLogPO();
                item.setActivity(e.getActivity());
                item.setStartTimestapMils(e.getStartTime());
                item.setEndTimestampMils(e.getEndTime());
                item.setAddTimestampMils(now);
                item.setUserId(user.getOpenId());
                mapper.insert(item);
            });
            return "ok";
        }
        return "failed";
    }
}
