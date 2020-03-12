package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
public class HeartRate {
    private String id;

    @Field("health_id")
    private String healthId;

    private String hr;

    @Field("check_start_time")
    private String checkStartTime;

    @Field("check_end_time")
    private String checkEndTime;

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
