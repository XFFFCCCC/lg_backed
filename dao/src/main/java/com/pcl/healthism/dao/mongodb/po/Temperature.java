package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 体温值
public class Temperature {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Temperature")
    private String temperature;            // 体温值

    @Field("Result")
    private String result;                  // 结论(-1、低温，0、正常，1、高温)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
