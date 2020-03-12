package com.pcl.healthism.dao.jdbc;

import com.pcl.healthism.dao.po.FoodEatenLogPO;
import com.pcl.healthism.dao.po.FoodInfoPO;
import com.pcl.healthism.dao.po.UserHealthInfoPO;
import org.springframework.context.annotation.DependsOn;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@Component
@DependsOn({"initDB"})
public class FoodLogJdbc {
    private final JdbcTemplate jdbcTemplate;

    public FoodLogJdbc(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 加载所有食物信息
     * */
    public List<FoodEatenLogPO> queryAll() {
        return jdbcTemplate.query("select * from food_eaten_log where log_id > 0 and status = 0", (row , index) -> {
            FoodEatenLogPO item = new FoodEatenLogPO();
            item.setLogId(row.getInt("log_id"));
            item.setUserMobile(row.getString("user_mobile"));
            item.setDescFoodUrl(row.getString("desc_food_url"));
            item.setMessageId(row.getLong("message_id"));
            item.setFoodUrl(row.getString("food_url"));
            item.setLatitude(row.getDouble("latitude"));
            item.setLongitude(row.getDouble("longitude"));
            item.setLogContent(row.getString("log_content"));
            item.setLogTimestamp(row.getLong("log_timestamp"));
            item.setLogType(row.getInt("log_type"));
            item.setUserId(row.getString("user_id"));
            item.setPreferenceStar(row.getInt("preference_star"));
            item.setFoodName(row.getString("food_name"));
            item.setWeight(row.getInt("weight"));
            item.setStatus(row.getInt("status"));
            return item;
        } );
    }

    /**
     * 加载所有食物信息
     * */
    public List<UserHealthInfoPO> queryUserAll() {
        return jdbcTemplate.query("select * from user_health_info where id > 0 ", (row , index) -> {
            UserHealthInfoPO item = new UserHealthInfoPO();
            item.setId(row.getInt("id"));
            item.setUserMobile(row.getString("user_mobile"));
            item.setSex(row.getInt("sex"));
            item.setInterventionPrograms(row.getString("intervention_programs"));
            item.setPhysiqueId(row.getInt("physique_id"));
            item.setUserId(row.getString("user_id"));
            item.setBloodGlucose(row.getDouble("blood_glucose"));
            item.setWeight(row.getInt("weight"));
            item.setHeight(row.getInt("height"));
            item.setBirthTimestampSecs(row.getLong("birth_timestamp_secs"));
            item.setStep(row.getInt("step"));
            item.setModTimestampMils(row.getLong("mod_timestamp_mils"));
            item.setAddTimestampMils(row.getLong("add_timestamp_mils"));
            return item;
        } );
    }


}
