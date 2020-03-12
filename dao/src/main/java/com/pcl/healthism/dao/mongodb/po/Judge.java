package com.pcl.healthism.dao.mongodb.po;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Judge {
    private String level;

    private String result;

    private String advice;

    @JsonProperty("advice_mark")
    private String adviceMark;
}
