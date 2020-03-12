package com.pcl.healthism.bussiness.manager.dto;

import lombok.Data;

@Data
public class UserMessageRequest {
    private String userId;
    private int page;
    private int pageNum;
}
