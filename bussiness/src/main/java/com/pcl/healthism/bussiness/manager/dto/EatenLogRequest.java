package com.pcl.healthism.bussiness.manager.dto;

import lombok.Data;

@Data
public class EatenLogRequest {
    private String userId;
    private int page;
    private int pageNum;
}
