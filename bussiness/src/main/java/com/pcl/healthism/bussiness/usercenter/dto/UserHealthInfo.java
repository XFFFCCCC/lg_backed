package com.pcl.healthism.bussiness.usercenter.dto;

import com.pcl.healthism.bussiness.common.tools.DateTool;
import com.pcl.healthism.bussiness.usercenter.entity.Physique;
import com.pcl.healthism.bussiness.usercenter.entity.Sex;
import com.pcl.healthism.dao.po.UserHealthInfoPO;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserHealthInfo {

    public static UserHealthInfo EMPTY = new UserHealthInfo("","","","","","", Physique.toList());

    private String height;
    private String weight;
    private String sex;
    private String bloodGlucose;
    private String physique;
    private String birthDay; //yyyy-MM-dd
    private List<String> physiques;

    public static UserHealthInfo from(UserHealthInfoPO userHealthInfoPO) {
        String birthDate = "";
        if (userHealthInfoPO.getBirthTimestampSecs() > 0) {
            birthDate = DateTool.toYMDstr(DateTool.fromSecs(userHealthInfoPO.getBirthTimestampSecs()));
        }
        return new UserHealthInfo(
                zeroToEmpty(userHealthInfoPO.getHeight()),
                zeroToEmpty(userHealthInfoPO.getWeight()),
                Sex.from(userHealthInfoPO.getSex()).getDesc(),
                zeroToEmpty(userHealthInfoPO.getBloodGlucose()),
                Physique.from(userHealthInfoPO.getPhysiqueId()).getDesc(),
                birthDate,
                Physique.toList());
    }

    private static<T extends Number> String zeroToEmpty(T number) {
        if (number instanceof Integer) {
            if (number.intValue() == 0) {return "";}
            return Integer.toString((Integer) number);
        } else if (number instanceof Double) {
            if (number.doubleValue() < 0.00001d) {
                return "";
            }
            return Double.toString((Double)number);
        } else if (number instanceof Float) {
            if (number.floatValue() < 0.00001f) {
                return "";
            }
            return Float.toString((Float) number);
        }
        return "";
    }
}
