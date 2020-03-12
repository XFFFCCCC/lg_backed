package com.pcl.healthism.bussiness.usercenter;

import com.google.common.collect.Maps;
import com.pcl.healthism.bussiness.common.tools.DateTool;
import com.pcl.healthism.bussiness.usercenter.entity.Physique;
import com.pcl.healthism.bussiness.usercenter.entity.Sex;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.dao.mapper.UserHealthInfoHistoryMapper;
import com.pcl.healthism.dao.mapper.UserHealthInfoMapper;
import com.pcl.healthism.dao.po.UserHealthInfoHistoryPO;
import com.pcl.healthism.dao.po.UserHealthInfoPO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class HealthInfoUpdater {

    private final UserHealthInfoMapper healthInfoMapper;
    private final UserHealthInfoHistoryMapper historyMapper;

    private static Logger logger = LoggerFactory.getLogger(HealthInfoUpdater.class);

    public void update(WxUser user, Map<String, Object> updateData) {
        UserHealthInfoPO healthInfoPO = healthInfoMapper.query(user.getOpenId());
        boolean isNewRecord = false;
        if (null == healthInfoPO) {
            isNewRecord = true;
            healthInfoPO = new UserHealthInfoPO();
            healthInfoPO.setUserId(user.getOpenId());
            healthInfoPO.setUserMobile(user.getUserMobile());
            healthInfoPO.setSex(user.getSex()); //默认使用微信的性别
            healthInfoPO.setAddTimestampMils(System.currentTimeMillis());
        }
        healthInfoPO.setModTimestampMils(System.currentTimeMillis());
        Map<String, String> newModData = new HashMap<>();
        for(Map.Entry<String, Object> item : updateData.entrySet()) {
            if (StringUtils.isEmpty(item.getValue())) {
                continue;
            }
            InfoUpdater updater = InfoUpdater.from(item.getKey());
            if (updater == InfoUpdater.NONE) {
                continue;
            }
            String newVal = updater.apply(healthInfoPO, item.getValue());
            newModData.put(item.getKey(), newVal);
        }
        saveHealthData(isNewRecord, healthInfoPO);
        saveHistoryData(user.getOpenId(), user.getUserMobile(), newModData);
    }

    private void saveHealthData(boolean isNewRecord, UserHealthInfoPO healthInfoPO) {
        if (isNewRecord) {
            healthInfoMapper.insert(healthInfoPO);
        } else {
            healthInfoMapper.update(healthInfoPO);
        }
    }

    private void saveHistoryData(String userId, String userMobile, Map<String, String> newModData) {
        if (newModData.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> item : newModData.entrySet()) {
            UserHealthInfoHistoryPO historyPO = new UserHealthInfoHistoryPO();
            historyPO.setUserId(userId);
            historyPO.setUserMobile(userMobile);
            historyPO.setData(item.getValue());
            historyPO.setType(item.getKey());
            historyPO.setAddTimestampMils(System.currentTimeMillis());
            historyMapper.insert(historyPO);
        }
    }

    private interface Trans {
        String apply(UserHealthInfoPO infoPO, Object value);
    }
    private enum InfoUpdater implements Trans{
        BIRTHDAY("birthDay") {
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                infoPO.setBirthTimestampSecs(DateTool.fromYearMonthToSecs(value.toString()));
                return infoPO.getBirthTimestampSecs() + "";
            }
        },
        BIRTHMONTH("birthMonth") {
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                infoPO.setBirthTimestampSecs(DateTool.fromYearMonthToSecs(value.toString()));
                return infoPO.getBirthTimestampSecs() + "";
            }
        },
        BIRTHYEAR("birthYear") {
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                infoPO.setBirthTimestampSecs(DateTool.fromYearMonthToSecs(value.toString()));
                return infoPO.getBirthTimestampSecs() + "";
            }
        },
        HEIGHT("height"){
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                String height = value.toString().toLowerCase().replace("cm", "").replace("厘米", "");
                infoPO.setHeight(Integer.valueOf(height));
                return infoPO.getHeight() + "";
            }
        },
        WEIGHT("weight"){
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                String weight = value.toString().replace("公斤", "").replace("kg", "");
                infoPO.setWeight(Double.valueOf(weight));
                return infoPO.getWeight() + "";
            }
        },
        HEAT ("heat") {
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                infoPO.setHeat(Double.valueOf(value.toString()));
                return infoPO.getHeat() + "";
            }
        },
        STEP("step"){
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                infoPO.setStep(Integer.valueOf(value.toString()));
                return infoPO.getStep() + "";
            }
        },
        SEX("sex"){
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                infoPO.setSex(Sex.from(value.toString()).getCode());
                return infoPO.getSex() + "";
            }
        },
        BLOODGLUCOSE("bloodGlucose"){
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                String blood = value.toString().replace("mmol/l", "");
                infoPO.setBloodGlucose(Double.valueOf(blood));
                return Double.toString(infoPO.getBloodGlucose());
            }
        },
        PHYSIQUE("physique"){
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                infoPO.setPhysiqueId(Physique.from(value.toString()).getId());
                return infoPO.getPhysiqueId() + "";
            }
        },
        NONE("nothing"){
            @Override
            public String apply(UserHealthInfoPO infoPO, Object value) {
                return "";
            }
        }
        ;
        private String key;
        private static Map<String, InfoUpdater> enumMap;

        static {
            enumMap = Maps.uniqueIndex(Arrays.asList(values()), l -> l.key);
        }

        InfoUpdater(String key) {
            this.key = key;
        }

        public String getKey() {
            return key;
        }

        public static InfoUpdater from(String key) {
            if (!enumMap.containsKey(key)) {
                logger.warn("try to update with unknown key: " + key);
                return NONE;
            }
            return enumMap.get(key);
        }
    }
}
