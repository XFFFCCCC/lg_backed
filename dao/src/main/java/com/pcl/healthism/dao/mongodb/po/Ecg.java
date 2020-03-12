package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 单导心电
public class Ecg {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Hr")
    private String hr;                      // 心率值

    @Field("EcgData")
    private String ecgData;                // 心电图数据

    private String nGain;                   // 增益

    @Field("Result")
    private String result;

    @Field("Analysis")
    private String analysis;                // 结论(5025对照说明详见附1)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;


}
