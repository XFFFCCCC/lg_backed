package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import lombok.Data;

@Data
// 迈克大夫动脉硬化
public class MicAetery {
    private String map;                // 平均脉压
    private String pp;                 // 脉冲压
    private String abi;                // 踝肱指数
    private String afiB;               // 心室颤动
    private String abiRange;          // 参考范围
}
