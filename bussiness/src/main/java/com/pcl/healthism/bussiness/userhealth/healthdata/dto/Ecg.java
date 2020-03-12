package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 单导心电
public class Ecg {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Hr")
    private String hr;                      // 心率值

    @JsonProperty("EcgData")
    private String ecgData;                // 心电图数据

    private String nGain;                   // 增益

    @JsonProperty("Result")
    private String result;

    @JsonProperty("Analysis")
    private String analysis;                // 结论(5025对照说明详见附1)

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;

}
