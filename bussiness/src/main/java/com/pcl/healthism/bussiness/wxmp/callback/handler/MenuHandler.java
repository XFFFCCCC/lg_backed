package com.pcl.healthism.bussiness.wxmp.callback.handler;

import com.pcl.healthism.bussiness.common.config.RobotConfig;
import com.pcl.healthism.bussiness.common.tools.StringTool;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserHealthReportService;
import com.pcl.healthism.bussiness.wxmp.common.service.WxUserStateService;
import com.pcl.healthism.bussiness.wxmp.config.WxMpProperties;
import com.pcl.healthism.bussiness.wxmp.menu.MenuKey;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.session.WxSessionManager;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutNewsMessage;
import org.springframework.stereotype.Component;

import java.util.Map;

import static me.chanjar.weixin.common.api.WxConsts.EventType;

@Slf4j
@Component
@RequiredArgsConstructor
public class MenuHandler extends AbstractHandler {
    private final WxMpProperties wxMpProperties;
    private final RobotConfig robotConfig;
    private final WxUserStateService wxUserStateService;
    private final com.pcl.healthism.bussiness.wxmp.common.service.WxUserHealthReportService reportService;


    @Override
    public WxMpXmlOutMessage handle(WxMpXmlMessage wxMessage,
                                    Map<String, Object> context, WxMpService weixinService,
                                    WxSessionManager sessionManager) {
        if (EventType.VIEW.equals(wxMessage.getEvent())) {
            return null;
        }
        MenuKey key = MenuKey.from(wxMessage.getEventKey());
        switch (key) {
            case RECORD_EMOTION:
            case RECORD_FOOD:
                return wxUserStateService.processMenu(wxMessage);
            case REPORT_HEALTH:
                return processDailyReport(wxMessage);
//            case RECORD_DAILY:
//                return processDailyReport(wxMessage);
//            case RECORD_WEEKLY:
//                return processWeeklyReport(wxMessage);
            default:break;
        }

        //默认提示为功能未实现
        return WxMpXmlOutMessage.TEXT().content("智能能力提升中!")
                .fromUser(wxMessage.getToUser()).toUser(wxMessage.getFromUser())
                .build();
    }

    private WxMpXmlOutMessage processDailyReport(WxMpXmlMessage message) {
//        WxMpXmlOutNewsMessage.Item article = new WxMpXmlOutNewsMessage.Item();
//        article.setTitle("您的健康日报");
//        article.setPicUrl(robotConfig.getDomain() + "/static/article.png");
//        article.setDescription("请点击查看您的私人定制健康日报");
//        article.setUrl(wxMpProperties.getJsDomain() + "/report?date=2019-11-21&type=daily" );
//        return WxMpXmlOutMessage.NEWS().addArticle(article)
//                .fromUser(message.getToUser())
//                .toUser(message.getFromUser())
//                .build();
        WxUserHealthReportService.Report report = reportService.getDailyReport(message.getFromUser());
        if (!report.isExist()) {
            return WxMpXmlOutMessage.TEXT().content(report.getDesc())
                    .fromUser(message.getToUser()).toUser(message.getFromUser())
                    .build();
        }
        WxMpXmlOutNewsMessage.Item article = new WxMpXmlOutNewsMessage.Item();
        article.setTitle("您的健康日报");
        article.setPicUrl(robotConfig.getDomain() + "/static/article.png");
        article.setDescription(report.getDesc());
        article.setUrl(wxMpProperties.getJsDomain() + "/report?url=" + StringTool.urlEncode(report.getUrl()));
        return WxMpXmlOutMessage.NEWS().addArticle(article)
                .fromUser(message.getToUser())
                .toUser(message.getFromUser())
                .build();
    }

    private WxMpXmlOutMessage processWeeklyReport(WxMpXmlMessage message) {
        WxMpXmlOutNewsMessage.Item article = new WxMpXmlOutNewsMessage.Item();
        article.setTitle("您的健康周报");
        article.setPicUrl(robotConfig.getDomain() + "/static/article.png");
        article.setDescription("请点击查看您的私人定制健康周报");
        article.setUrl(wxMpProperties.getJsDomain() + "/report?date=2019-11-17~2019-11-23&type=weekly" );
        return WxMpXmlOutMessage.NEWS().addArticle(article)
                .fromUser(message.getToUser())
                .toUser(message.getFromUser())
                .build();
//        WxUserHealthReportService.Report report = reportService.getWeeklyReport(message.getFromUser());
//        if (!report.isExist()) {
//            return WxMpXmlOutMessage.TEXT().content(report.getDesc())
//                    .fromUser(message.getToUser()).toUser(message.getFromUser())
//                    .build();
//        }
//        WxMpXmlOutNewsMessage.Item article = new WxMpXmlOutNewsMessage.Item();
//        article.setTitle("您的健康周报");
//        article.setPicUrl(robotConfig.getDomain() + "/emotion/static/article.png");
//        article.setDescription(report.getDesc());
//        article.setUrl(wxMpProperties.getJsDomain() + "/report?date=" + report.getDate() +"&type=weekly" );
//        return WxMpXmlOutMessage.NEWS().addArticle(article)
//                .fromUser(message.getToUser())
//                .toUser(message.getFromUser())
//                .build();
    }


}
