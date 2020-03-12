package com.pcl.healthism.dao.jdbc;

import com.pcl.healthism.dao.po.FoodInfoPO;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.context.annotation.DependsOn;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@DependsOn({"initDB"})
public class FoodInfoJdbc {
    private final JdbcTemplate jdbcTemplate;

    public FoodInfoJdbc(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * 加载所有食物信息
     * */
    public List<FoodInfoPO> queryAll() {
        return jdbcTemplate.query("select * from food_info where food_id > 0", (row , index) -> {
            FoodInfoPO item = new FoodInfoPO();
            item.setFoodId(row.getInt("food_id"));
            item.setFoodName(row.getString("food_name"));
            item.setCalories(row.getDouble("calories"));
            item.setCarbohydrates(row.getDouble("carbohydrates"));
            item.setFat(row.getDouble("fat"));
            item.setProtein(row.getDouble("protein"));
            item.setCellulose(row.getDouble("cellulose"));
            return item;
        } );
    }
}
