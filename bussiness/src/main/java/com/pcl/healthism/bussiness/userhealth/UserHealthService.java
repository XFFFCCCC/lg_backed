package com.pcl.healthism.bussiness.userhealth;

import com.pcl.healthism.bussiness.userhealth.dto.UserHealthInfo;
import com.pcl.healthism.bussiness.userhealth.dto.UserUpdateRequest;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserService;
import com.pcl.healthism.dao.mapper.UserHealthInfoMapper;
import com.pcl.healthism.dao.po.UserHealthInfoPO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserHealthService {

    private final UserHealthInfoMapper healthInfoMapper;
    private final HealthInfoUpdater healthInfoUpdater;
    private final WxUserService wxUserService;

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


}
