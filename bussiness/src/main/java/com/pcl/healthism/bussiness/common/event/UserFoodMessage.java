package com.pcl.healthism.bussiness.common.event;

import com.pcl.healthism.dao.po.FoodEatenLogPO;
import javafx.beans.binding.ObjectExpression;
import org.springframework.context.ApplicationEvent;

import java.util.List;

public class UserFoodMessage extends ApplicationEvent {

    private String userId;
    private String message;
    private List<FoodEatenLogPO> foodEatenLogPOS;

    public UserFoodMessage(Object source, String userId, String message, List<FoodEatenLogPO> foodEatenLogPOS) {
        super(source);
        this.userId = userId;
        this.message = message;
        this.foodEatenLogPOS = foodEatenLogPOS;
    }

    public String getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }

    public List<FoodEatenLogPO> getFoodEatenLogPOS() {
        return foodEatenLogPOS;
    }
}
