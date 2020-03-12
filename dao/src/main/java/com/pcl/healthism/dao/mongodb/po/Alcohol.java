package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 酒精浓度
public class Alcohol {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("Alcohol")
    private String alcohol;                   // 酒精浓度值（单位 mg/100ml）

    @Field("AlcoholImg")
    private String alcoholImg;                // (双佳服务器上传的是图片地址，其它是图片二进制)Base64字符串

    @Field("ErrCode")
    private String errCode;                   // (-10:未找到图片 ,-11: 上传异常,-12 服务器返回空值；其它服务器返回）错误代码

    @Field("ErrInfo")
    private String errInfo;                   // 错误信息

    @Field("Result")
    private String result;                    // 结论(0:正常 1：饮酒 2：醉酒)

    @Field("AlcoholRange")
    private String alcoholRange;              // 参考范围

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    Judge judge;
}
