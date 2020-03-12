package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 血氧
public class BloodOxygen {

    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Oxygen")
    private String oxygen;                       // 血氧值

    @Field("OxygenList")
    private String oxygenList;                  // 血氧列表值

    @Field("Bpm")
    private String bpm;                         // 脉率值

    @Field("BpmList")
    private String bpmList;                     // 脉率列表值

    @Field("Result")
    private String result;                      // 结论(-1、低血氧，0、正常血氧)

    @Field("StartTime")
    private String startTime;                   // 开始时间

    @Field("EndTime")
    private String endTime;                     // 结束时间

    @Field("SecondCount")
    private String secondCount;                 // 总测量秒数

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deleteAt;

    Judge judge;

}
