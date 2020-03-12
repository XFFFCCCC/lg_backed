package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
//血尿酸
public class Ua {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Ua")
    private String ua;                     // 尿酸值

    @Field("Result")
    private String result;                // 结论:(-1、低，0、正常，1、高)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
