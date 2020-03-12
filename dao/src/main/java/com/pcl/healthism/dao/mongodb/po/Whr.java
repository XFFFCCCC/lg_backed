package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 腰臀比
public class Whr {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Waistline")
    private String waistline;                // 腰围

    @Field("Hipline")
    private String hipline;                  // 臀围

    @Field("Whr")
    private String whr;                      // 腰臀比

    @Field("Result")
    private String result;                  //  结论(0:正常，1：中心性肥胖)

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judgeWaistline;

    Judge judgeWhr;
}
