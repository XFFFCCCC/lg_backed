package com.pcl.healthism.bussiness.userhealth.healthdata.impl;

import com.pcl.healthism.bussiness.userhealth.healthdata.HealthDataAuth;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.security.MessageDigest;
import java.util.Base64;

@Slf4j
@Service
public class HealthDataAuthImpl implements HealthDataAuth {
    private MessageDigest sha;

    private final static String SECRET = "pcl!1@2#3%he&bai*k";

    @PostConstruct
    private void init() throws Exception{
        sha = MessageDigest.getInstance("SHA-1");
    }

    @Override
    public String getAuth(String aCode, String body)  {
        sha.update(getEncodeBytes(aCode, body));
        return Base64.getEncoder().encodeToString(sha.digest());
    }

    private byte[] getEncodeBytes(String aCode, String body) {
        return Base64.getEncoder().encode((aCode+body+SECRET).getBytes());
    }

    @Override
    public boolean auth(String aCode, String body, String auth)  {
        String checkAuth = getAuth(aCode, body);
        return checkAuth.equals(auth);
    }
}
