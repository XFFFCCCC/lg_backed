package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 肺活量
public class Lung {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Lung")
    private String lung;                    // 肺活量

    @Field("FVC")
    private double fvc;                     // 用力肺活量

    @Field("FEV1")
    private double fev1;                    // 用力呼气1秒量

    @Field("PEF")
    private double pef;                     // 呼气峰值流速

    @Field("PEF25")
    private double pef25;                   // 25% 肺活量时的用力呼气流速

    @Field("PEF75")
    private double pef75;                   // 75% 肺活量时的用力呼气流速

    @Field("PEF2575")
    private double pef2575;                 // 25% 肺活量到75%肺活量之间的平均呼气流速

    @Field("Result")
    private String result;                  // 结果（暂无）

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
