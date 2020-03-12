package com.pcl.healthism.bussiness.wxmp.common.service.session;

import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserService;
import com.pcl.healthism.dao.mapper.WxUserSessionMapper;
import com.pcl.healthism.dao.po.WxUserSessionPO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SessionFactory {
    private final WxUserSessionMapper sessionMapper;
    private final WxUserService userService;

    public WxSession build(String userId) {
        WxUserSessionPO sessionPO = query(userId);
        WxUser user = userService.get(userId);
        if (user.emptyUser()) {
            throw new IllegalStateException("user load error, userId=" + userId);
        }
        if (sessionPO == null) {
            sessionPO = new WxUserSessionPO();
            sessionPO.setState(WxUserState.INIT.getCode());
            sessionPO.setData("");
            sessionPO.setUserId(userId);
        }
        return new WxSession(sessionMapper, sessionPO, user);
    }

    private WxUserSessionPO query(String userId) {
        return sessionMapper.query(userId);
    }


}
