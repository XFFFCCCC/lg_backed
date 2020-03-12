package com.pcl.healthism.bussiness.wxmp.callback.transform;

import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.dao.po.WxUserInfoPO;

public class WxUserTrasform {

    public static WxUserInfoPO from(WxUser user) {
        WxUserInfoPO userInfoPO = new WxUserInfoPO();
        userInfoPO.setMpOpenId(user.getOpenId());
        userInfoPO.setCity(nullToEmpty(user.getCity()));
        userInfoPO.setCountry(nullToEmpty(user.getCountry()));
        userInfoPO.setHeadImgUrl(nullToEmpty(user.getHeadImgUrl()));
        userInfoPO.setLanguage(nullToEmpty(user.getLanguage()));
        userInfoPO.setNickName(nullToEmpty(user.getNickname()));
        userInfoPO.setProvince(nullToEmpty(user.getProvince()));
        userInfoPO.setRemark(nullToEmpty(user.getRemark()));
        userInfoPO.setSex(user.getSex());
        userInfoPO.setSubscribeTime(user.getSubscribeTime());
        userInfoPO.setSubscribeScene(nullToEmpty(user.getSubscribeScene()));
        userInfoPO.setUnionId(nullToEmpty(user.getUnionId()));
        userInfoPO.setUserMobile("");
        long current = System.currentTimeMillis();
        userInfoPO.setAddTimestampMils(current);
        userInfoPO.setModTimestampMils(current);
        return userInfoPO;
    }

    private static String nullToEmpty(String t) {
        return t == null ? "" : t;
    }
}
