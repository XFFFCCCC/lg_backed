package com.pcl.healthism.bussiness.manager;

import com.pcl.healthism.bussiness.manager.dto.*;
import com.pcl.healthism.dao.po.FoodEatenLogPO;
import com.pcl.healthism.dao.po.UserEatenLogPO;

import java.util.List;

public interface UserManagerService {

    UserList getUsers();

    UserMessage getUserMessage(UserMessageRequest request);

    String editRecord(FoodRecord record);

    String replyUser(ManagerReply reply);

    Object userHealthSummary(String userId);

    PersonInfo personInfo(String userId);

    Object allFoodLogs();

    Object allHealthInfo();

    UserEatenLog getUserEatenLog(EatenLogRequest request);

    String deleteEatenLog(DelEatenLogRequest request);
}
