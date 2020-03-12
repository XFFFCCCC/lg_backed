package com.pcl.healthism.bussiness.userhealth.healthdata.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
// 尿液分析
public class Urinalysis {
    private String id;

    @JsonProperty("health_id")
    private String healthId;

    @JsonProperty("URO")
    private int uro;                        // 尿胆原

    @JsonProperty("BLD")
    private int bld;                        // 潜血

    @JsonProperty("BIL")
    private int bil;                        // 胆红素

    @JsonProperty("KET")
    private int ket;                        // 酮体

    @JsonProperty("LEU")
    private int leu;                        // 白细胞

    @JsonProperty("GLU")
    private int glu;                        // 葡萄糖

    @JsonProperty("PRO")
    private int pro;                        // 蛋白质

    @JsonProperty("PH")
    private int ph;                         // 酸碱度

    @JsonProperty("NIT")
    private int nit;                        // 亚硝酸盐

    @JsonProperty("SG")
    private int sg;                         // 比重

    @JsonProperty("VC")
    private int vc;                         // 维生素

    @JsonProperty("MAL")
    private int mal;                        // 微白蛋白

    @JsonProperty("CR")
    private int cr;                         // 肌酐

    @JsonProperty("UCA")
    private int uca;                        // 钙离子

    @JsonProperty("Result")
    private int result;                     // 结果

    @JsonProperty("created_at")
    private String createdAt;

    @JsonProperty("updated_at")
    private String updatedAt;

    @JsonProperty("deleted_at")
    private String deletedAt;

    @JsonProperty("uro_result")
    private String uroResult;

    @JsonProperty("bld_result")
    private String bldResult;

    @JsonProperty("bil_result")
    private String bilResult;

    @JsonProperty("ket_result")
    private String ketResult;

    @JsonProperty("leu_result")
    private String leuResult;

    @JsonProperty("glu_result")
    private String gluResult;

    @JsonProperty("pro_result")
    private String proResult;

    @JsonProperty("ph_result")
    private String phResult;

    @JsonProperty("nit_result")
    private String nitResult;

    @JsonProperty("sg_result")
    private String sgResult;

    @JsonProperty("vc_result")
    private String vcResult;

    @JsonProperty("mal_result")
    private String malResult;

    @JsonProperty("cr_result")
    private String crResult;

    @JsonProperty("uca_result")
    private String ucaResult;

}
