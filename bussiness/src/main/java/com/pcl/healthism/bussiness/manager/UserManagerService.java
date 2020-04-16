package com.pcl.healthism.bussiness.manager;

import com.pcl.healthism.bussiness.manager.dto.*;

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

    String postOneMessageToUser(String userId);
}
