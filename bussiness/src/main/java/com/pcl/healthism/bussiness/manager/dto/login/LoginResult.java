package com.pcl.healthism.bussiness.manager.dto.login;

import lombok.Data;

@Data
public class LoginResult {

    public static final LoginResult FAILED = new LoginResult();
    private String mmp;
}
