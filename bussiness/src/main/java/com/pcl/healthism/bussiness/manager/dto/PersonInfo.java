package com.pcl.healthism.bussiness.manager.dto;

import java.util.List;

public class PersonInfo {
    private String height;
    private String weight;
    private String sex;
    private String bloodGlucose;
    private String physique;
    private List<String> interventionPrograms;
    private String birthday;

    public PersonInfo(String height, String weight, String sex, String bloodGlucose, String physique, List<String> interventionPrograms, String birthday) {
        this.height = height;
        this.weight = weight;
        this.sex = sex;
        this.bloodGlucose = bloodGlucose;
        this.physique = physique;
        this.interventionPrograms = interventionPrograms;
        this.birthday = birthday;
    }

    public String getHeight() {
        return height;
    }

    public String getWeight() {
        return weight;
    }

    public String getSex() {
        return sex;
    }

    public String getBloodGlucose() {
        return bloodGlucose;
    }

    public String getPhysique() {
        return physique;
    }

    public List<String> getInterventionPrograms() {
        return interventionPrograms;
    }

    public String getBirthday() {
        return birthday;
    }
}
