package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.pcl.healthism.dao.mongodb.po.Judge;
import lombok.Data;

@Data
// 酒精浓度
public class Alcohol {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("Alcohol")
    private String alcohol;                   // 酒精浓度值（单位 mg/100ml）

    @JsonProperty("AlcoholImg")
    private String alcoholImg;                // (双佳服务器上传的是图片地址，其它是图片二进制)Base64字符串

    @JsonProperty("ErrCode")
    private String errCode;                   // (-10:未找到图片 ,-11: 上传异常,-12 服务器返回空值；其它服务器返回）错误代码

    @JsonProperty("ErrInfo")
    private String errInfo;                   // 错误信息

    @JsonProperty("Result")
    private String result;                    // 结论(0:正常 1：饮酒 2：醉酒)

    @JsonProperty("AlcoholRange")
    private String alcoholRange;              // 参考范围

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    Judge judge;
}
