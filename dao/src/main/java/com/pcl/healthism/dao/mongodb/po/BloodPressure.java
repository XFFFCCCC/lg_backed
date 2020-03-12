package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 血压
public class BloodPressure {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("HighPressure")
    private String highPressure;           // （收缩压）高压

    @Field("LowPressure")
    private String lowPressure;            // （舒张压）低压

    @Field("Pulse")
    private String pulse;                   // 脉搏

    @Field("Result")
    private String result;                  // 结论(-1、低压，0、正常，1、正常高压 2、轻度高压 3、中度高压 4、重度高压)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;

    private String text;
}
