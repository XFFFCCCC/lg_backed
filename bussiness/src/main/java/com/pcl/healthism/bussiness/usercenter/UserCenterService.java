package com.pcl.healthism.bussiness.usercenter;

import com.pcl.healthism.bussiness.usercenter.dto.UserHealthInfo;
import com.pcl.healthism.bussiness.usercenter.dto.UserModifyRequest;
import com.pcl.healthism.bussiness.usercenter.dto.UserUpdateRequest;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserService;
import com.pcl.healthism.dao.mapper.UserHealthInfoMapper;
import com.pcl.healthism.dao.mapper.WxUserInfoMapper;
import com.pcl.healthism.dao.po.UserHealthInfoPO;
import com.pcl.healthism.dao.po.WxUserInfoPO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserCenterService  {

    private final UserHealthInfoMapper healthInfoMapper;
    private final HealthInfoUpdater healthInfoUpdater;
    private final WxUserService wxUserService;
    private final WxUserInfoMapper userInfoMapper;

    private static Pattern PHONE_PATTRN = Pattern.compile("^1([38][0-9]|4[579]|5[0-3,5-9]|6[6]|7[0135678]|9[89])\\d{8}$");

    public WxUser userInfo(String openId) {
        WxUser user = wxUserService.get(openId);
        return user.emptyUser() ? null : user;
    }

    public UserHealthInfo queryHealth(String openId) {
        WxUser wxMpUser = wxUserService.get(openId);
        if (wxMpUser.emptyUser()) {
            log.error("couldn't get wx user info, openId={}", openId);
            return UserHealthInfo.EMPTY;
        }
        UserHealthInfoPO userHealthInfoPO = healthInfoMapper.query(openId);
        if (null == userHealthInfoPO) {
            return UserHealthInfo.EMPTY;
        }
        return UserHealthInfo.from(userHealthInfoPO);
    }

    public boolean updateHealthInfo(UserUpdateRequest request) {
        WxUser wxMpUser = wxUserService.get(request.getOpenId());
        if (wxMpUser.emptyUser()) {
            log.error("couldn't get wx user info, openId={}", request.getOpenId());
            return false;
        }
        healthInfoUpdater.update(wxMpUser, request.getData());
        return true;
    }

    public boolean modPhone(UserModifyRequest request) {
        if (!PHONE_PATTRN.matcher(request.getPhoneNumber()).find()) {
            log.error("非法手机号，request={}", request);
            return false;
        }
        WxUserInfoPO infoPO = userInfoMapper.query(request.getOpenId());
        if (null == infoPO) {
            return false;
        }
        String oldPhone = infoPO.getUserMobile();
        if (oldPhone.equals(request.getPhoneNumber())) {
            return true;
        }
        infoPO.setUserMobile(request.getPhoneNumber());
        infoPO.setModTimestampMils(System.currentTimeMillis());
        userInfoMapper.update(infoPO);
        wxUserService.refresh(request.getOpenId());
        return true;
    }

}
