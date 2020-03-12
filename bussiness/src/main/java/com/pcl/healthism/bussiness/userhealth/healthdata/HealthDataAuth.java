package com.pcl.healthism.bussiness.userhealth.healthdata;

public interface HealthDataAuth {

    String getAuth(String aCode, String body);

    boolean auth(String aCode, String body, String auth);
}
