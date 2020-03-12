package com.pcl.healthism.bussiness.wxmp.callback.handler;

import com.pcl.healthism.bussiness.common.service.recognition.VoiceRecognition;
import com.pcl.healthism.bussiness.common.tools.FutureTool;
import com.pcl.healthism.bussiness.common.tools.JsonTool;
import com.pcl.healthism.bussiness.wxmp.callback.builder.WxImageBuilder;
import com.pcl.healthism.bussiness.wxmp.callback.builder.WxTextBuilder;
import lombok.AllArgsConstructor;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.common.session.WxSessionManager;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import me.chanjar.weixin.mp.bean.result.WxMpUser;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Map;
import java.util.concurrent.Future;

import static me.chanjar.weixin.common.api.WxConsts.XmlMsgType;

/**
 * @author Binary Wang(https://github.com/binarywang)
 */
@Component
@AllArgsConstructor
public class MsgHandler extends AbstractHandler {

    private VoiceRecognition voiceRecognition;

    @Override
    public WxMpXmlOutMessage handle(WxMpXmlMessage wxMessage,
                                    Map<String, Object> context, WxMpService weixinService,
                                    WxSessionManager sessionManager) {

        if (!wxMessage.getMsgType().equals(XmlMsgType.EVENT)) {
            //TODO 可以选择将消息保存到本地
        }

        //当用户输入关键词如“你好”，“客服”等，并且有客服在线时，把消息转发给在线客服
        try {
            if (StringUtils.startsWithAny(wxMessage.getContent(), "你好", "客服")
                    && weixinService.getKefuService().kfOnlineList()
                    .getKfOnlineList().size() > 0) {
                return WxMpXmlOutMessage.TRANSFER_CUSTOMER_SERVICE()
                        .fromUser(wxMessage.getToUser())
                        .toUser(wxMessage.getFromUser()).build();
            }


            if (wxMessage.getMsgType().equals(XmlMsgType.IMAGE)) {
                return new WxImageBuilder().build(wxMessage.getMediaId(), wxMessage, null);
            }

            //weixinService.get

            if (wxMessage.getMsgType().equals(XmlMsgType.VOICE)) {
                logger.info("voice message", JsonTool.serialize(wxMessage));
//            return WxMpXmlOutMessage.VOICE().mediaId(wxMessage.getMediaId())
//                    .fromUser(wxMessage.getToUser())
//                    .toUser(wxMessage.getFromUser())
//                    .build();

                File file = weixinService.getMaterialService().mediaDownload(wxMessage.getMediaId());
                Future<String> str = voiceRecognition.asyncRecongnition(file.getPath());
                return new WxTextBuilder().build(FutureTool.get(str, "未能识别"), wxMessage, weixinService);
            }

            WxMpUser user = weixinService.getUserService().userInfo(wxMessage.getFromUser());


            //TODO 组装回复消息
            String content = "收到" + user.getNickname() + "信息内容：" + wxMessage.getContent();

            return new WxTextBuilder().build(content, wxMessage, weixinService);
        } catch (WxErrorException e) {
            e.printStackTrace();

            return new WxTextBuilder().build(e.getMessage(), wxMessage, weixinService);
        }


    }

}
