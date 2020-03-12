package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 总胆固醇
public class Chol {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Chol")
    private String chol;                // 总胆固醇值

    @Field("Result")
    private String result;              // 结论(-1、低，0、正常，1、高  2、过高)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
