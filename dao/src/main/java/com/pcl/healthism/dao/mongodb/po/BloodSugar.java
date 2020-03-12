package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 血糖
public class BloodSugar {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("BloodSugar")
    private String bloodSugar;                    // 血糖值

    @Field("BloodSugarType")
    private String bloodSugarType;                // 血糖类型(1、餐前血糖，2、餐后血糖，3、随机血糖)

    @Field("Result")
    private String result;                         // 结论(-1、低血糖，0、正常，1、偏高 2、高)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;

}
