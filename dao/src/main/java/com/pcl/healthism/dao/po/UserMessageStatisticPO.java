package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class UserMessageStatisticPO {

    private String userId;
    private String userMobile;
    private int count;

}
