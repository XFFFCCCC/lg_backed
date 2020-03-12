package com.pcl.healthism.dao.mongodb.po;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
// 尿液分析
public class Urinalysis {
    private String id;

    @Field("health_id")
    private String healthId;

    @Field("URO")
    private int uro;                        // 尿胆原

    @Field("BLD")
    private int bld;                        // 潜血

    @Field("BIL")
    private int bil;                        // 胆红素

    @Field("KET")
    private int ket;                        // 酮体

    @Field("LEU")
    private int leu;                        // 白细胞

    @Field("GLU")
    private int glu;                        // 葡萄糖

    @Field("PRO")
    private int pro;                        // 蛋白质

    @Field("PH")
    private int ph;                         // 酸碱度

    @Field("NIT")
    private int nit;                        // 亚硝酸盐

    @Field("SG")
    private int sg;                         // 比重

    @Field("VC")
    private int vc;                         // 维生素

    @Field("MAL")
    private int mal;                        // 微白蛋白

    @Field("CR")
    private int cr;                         // 肌酐

    @Field("UCA")
    private int uca;                        // 钙离子

    @Field("Result")
    private int result;                     // 结果

    @Field("created_at")
    private String createdAt;

    @Field("updated_at")
    private String updatedAt;

    @Field("deleted_at")
    private String deletedAt;

    @Field("uro_result")
    private String uroResult;

    @Field("bld_result")
    private String bldResult;

    @Field("bil_result")
    private String bilResult;

    @Field("ket_result")
    private String ketResult;

    @Field("leu_result")
    private String leuResult;

    @Field("glu_result")
    private String gluResult;

    @Field("pro_result")
    private String proResult;

    @Field("ph_result")
    private String phResult;

    @Field("nit_result")
    private String nitResult;

    @Field("sg_result")
    private String sgResult;

    @Field("vc_result")
    private String vcResult;

    @Field("mal_result")
    private String malResult;

    @Field("cr_result")
    private String crResult;

    @Field("uca_result")
    private String ucaResult;
}
