package com.pcl.healthism.bussiness.manager;

import com.pcl.healthism.bussiness.manager.dto.login.LoginRequest;
import com.pcl.healthism.bussiness.manager.dto.login.LoginResult;

public interface LoginService {

    LoginResult login(LoginRequest request);
}
