package com.pcl.healthism.bussiness.wxmp.callback.handler;

import com.pcl.healthism.bussiness.wxmp.callback.builder.WxTextBuilder;
import com.pcl.healthism.bussiness.wxmp.callback.transform.WxUserTrasform;
import com.pcl.healthism.bussiness.wxmp.common.entity.WxUser;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserService;
import com.pcl.healthism.dao.mapper.WxUserInfoMapper;
import com.pcl.healthism.dao.po.WxUserInfoPO;
import lombok.AllArgsConstructor;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.common.session.WxSessionManager;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 微信用户订阅处理
 */
@Component
@AllArgsConstructor
public class SubscribeHandler extends AbstractHandler {

    private WxUserInfoMapper wxUserInfoMapper;
    private WxUserService wxUserService;

    @Override
    public WxMpXmlOutMessage handle(WxMpXmlMessage wxMessage,
                                    Map<String, Object> context, WxMpService weixinService,
                                    WxSessionManager sessionManager) throws WxErrorException {
        WxUser userWxInfo = null;
        //获取微信用户基本信息
        userWxInfo = wxUserService.get(wxMessage.getFromUser());
        //再次关注的用户
        if (isRepeat(wxMessage)) {
            return new WxTextBuilder().build(welcomeMessage(userWxInfo) , wxMessage, weixinService);
        }

        this.logger.info("新关注用户 OPENID: " + wxMessage.getFromUser());
        if(userWxInfo.emptyUser()) {
            //保存关注用户的openId等信息，以便后续更新
            userWxInfo  =new WxUser();
            userWxInfo.setOpenId(wxMessage.getFromUser());
            userWxInfo.setNickname(wxMessage.getFriendUserName());
            userWxInfo.setSubscribeScene(wxMessage.getScene());
        }
        saveNewWxUserInfo(userWxInfo);
        try {
            //处理扫码关注的单独逻辑，比如扫码关注后发些奖励之类的
            WxMpXmlOutMessage responseResult =  handleSpecial(wxMessage);
            if (responseResult != null) {
                return responseResult;
            }
        } catch (Exception e) {
            this.logger.error(e.getMessage(), e);
        }

        return new WxTextBuilder().build(welcomeMessage(userWxInfo) , wxMessage, weixinService);
    }

    private String welcomeMessage(WxUser wxUser) {
        return (wxUser != null ? wxUser.getNickname() : "尊敬的用户") + "，欢迎来到健康医疗助手\n" +
                "1. 请点击菜单我的-绑定手机，按提示输入手机号绑定\n" +
                "2. 如提示‘要求使用你的地理位置’，请点击‘允许使用’\n" +
                "3. 您可以对我说‘我吃了xx’，然后给我发一张食物图片来记录您的饮食\n" +
                "   更多精彩功能说明，请点击菜单我的-用户手册，感谢您的关注！";
    }

    private boolean isRepeat(WxMpXmlMessage message) {
        return wxUserInfoMapper.query(message.getFromUser()) != null;
    }

    private void saveNewWxUserInfo(WxUser user) {
        if (user == null || user.emptyUser()) {
            return;
        }
        WxUserInfoPO userInfoPO = WxUserTrasform.from(user);
        wxUserInfoMapper.insert(userInfoPO);
    }

    /**
     * 处理特殊请求，比如如果是扫码进来的，可以做相应处理
     */
    private WxMpXmlOutMessage handleSpecial(WxMpXmlMessage wxMessage)
        throws Exception {
        //TODO
        return null;
    }

}
