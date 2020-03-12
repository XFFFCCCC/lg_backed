package com.pcl.healthism.bussiness.wxmp.common.service.session;

import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUserState;
import com.pcl.healthism.dao.mapper.WxUserSessionMapper;
import com.pcl.healthism.dao.po.WxUserSessionPO;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class WxSession {
    private final WxUserSessionMapper sessionMapper;
    private final WxUserSessionPO sessionPO;
    private final WxUser user;

    private boolean forceCancelled;
    private WxUserState fromState;

    public boolean isForceCancelled() {
        return forceCancelled;
    }

    public void setForceCancelled(boolean forceCancelled) {
        this.forceCancelled = forceCancelled;
    }

    public double getLongitude() {
        return sessionPO.getLongitude();
    }

    public double getLatitude() {
        return sessionPO.getLatitude();
    }

    public WxUserState fromState() {
        return fromState;
    }

    public void setFromState(WxUserState fromState) {
        this.fromState = fromState;
    }

    public WxUserState getState() {
        return WxUserState.from(sessionPO.getState());
    }

    public String getSessionData() {
        return sessionPO.getData();
    }

    public WxUser getUser() {
        return user;
    }

    public void save() {
        sessionPO.setModTimestampMils(System.currentTimeMillis());
        if (sessionPO.getId() > 0) {
            sessionMapper.update(sessionPO);
        } else {
            sessionMapper.insert(sessionPO);
        }
    }

    public WxSession changeState(WxUserState state) {
        sessionPO.setState(state.getCode());
        return this;
    }

    public WxSession change(WxUserState state, String data) {
        sessionPO.setState(state.getCode());
        sessionPO.setData(data);
        return this;
    }

    public WxSession changeData(String data) {
        sessionPO.setData(data);
        return this;
    }

    public String toString() {
        return sessionPO.toString();
    }

}
