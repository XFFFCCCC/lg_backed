package com.pcl.healthism.bussiness.manager.impl;

import com.pcl.healthism.bussiness.manager.security.Manager;
import com.pcl.healthism.bussiness.manager.LoginService;
import com.pcl.healthism.bussiness.manager.dto.login.LoginRequest;
import com.pcl.healthism.bussiness.manager.dto.login.LoginResult;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {
    @Override
    public LoginResult login(LoginRequest request) {
        if (Manager.from(request.getUserName()) == Manager.NONE) {
            return LoginResult.FAILED;
        }
        return verifyPassword(request);
    }

    private LoginResult verifyPassword(LoginRequest request) {
         if (request.getPassword().equals(Manager.from(request.getUserName()).getSecret())) {
             LoginResult result = new LoginResult();
             result.setMmp(request.getUserName());
             return result;
         }
         return LoginResult.FAILED;
    }
}
