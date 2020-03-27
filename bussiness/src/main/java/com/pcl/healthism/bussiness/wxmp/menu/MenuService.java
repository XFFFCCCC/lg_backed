package com.pcl.healthism.bussiness.wxmp.menu;

import com.google.common.collect.Lists;
import com.pcl.healthism.bussiness.wxmp.config.WxMpProperties;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.api.WxConsts;
import me.chanjar.weixin.common.bean.menu.WxMenu;
import me.chanjar.weixin.common.bean.menu.WxMenuButton;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;

@AllArgsConstructor
@Service
@Slf4j
public class MenuService {
    private final MenuTagService menuTagService;
    private final WxMpService wxMpService;
    private final WxMpProperties wxMpProperties;

    @PostConstruct
    private void init() {
        delete();
        create();
    }

    private WxMenu defaultMenu() {
        WxMenu menu = new WxMenu();
        WxMenuButton recordButton = new WxMenuButton();
        WxMenuButton mineButton = new WxMenuButton();
        WxMenuButton detectButton = new WxMenuButton();
        menu.setButtons(Lists.newArrayList(recordButton, detectButton, mineButton));

        //报告
        recordButton.setName("上报");
        //记录情绪
        WxMenuButton emotion = new WxMenuButton();
        emotion.setName("情绪记录");
        emotion.setType(WxConsts.MenuButtonType.CLICK);
        emotion.setKey(MenuKey.RECORD_EMOTION.getCode());


        WxMenuButton event = new WxMenuButton();
        event.setName("活动记录");
        event.setType(WxConsts.MenuButtonType.VIEW);
        event.setUrl(wxMpProperties.getJsDomain() + "/activity");
        event.setKey(MenuKey.RECORD_EVENT.getCode());

        WxMenuButton food = new WxMenuButton();
        food.setName("食物记录");
        food.setType(WxConsts.MenuButtonType.CLICK);
        food.setKey(MenuKey.RECORD_FOOD.getCode());
        recordButton.setSubButtons(Lists.newArrayList(food, emotion, event));

        //检测
        detectButton.setName("检测");
        WxMenuButton mapButton = new WxMenuButton();
        mapButton.setName("心理检测");
        mapButton.setType(WxConsts.MenuButtonType.VIEW);
        mapButton.setUrl("https://health.pcl.ac.cn/lg/wxmp/mentalsurvey");

        WxMenuButton physiqueButton = new WxMenuButton();
        physiqueButton.setName("体质检测");
        physiqueButton.setType(WxConsts.MenuButtonType.VIEW);
        physiqueButton.setUrl("https://health.pcl.ac.cn/lg/wxmp/lglogin");

        WxMenuButton sleepButton = new WxMenuButton();
        sleepButton.setName("睡眠评估");
        sleepButton.setType(WxConsts.MenuButtonType.VIEW);
        sleepButton.setUrl("https://health.pcl.ac.cn/lg/wxmp/sleepsurvey");

        WxMenuButton habitButton = new WxMenuButton();
        habitButton.setName("生活习惯");
        habitButton.setType(WxConsts.MenuButtonType.VIEW);
        habitButton.setUrl("https://health.pcl.ac.cn/lg/wxmp/habitsurvey");

        detectButton.setSubButtons(Lists.newArrayList(mapButton, physiqueButton, sleepButton, habitButton));

        //我的
        mineButton.setName("我的");

        WxMenuButton center = new WxMenuButton();
        center.setName("个人中心");
        center.setType(WxConsts.MenuButtonType.VIEW);
        center.setUrl(wxMpProperties.getJsDomain() + "/");

        WxMenuButton report = new WxMenuButton();
        report.setName("健康报告");
        report.setType(WxConsts.MenuButtonType.CLICK);
        report.setKey(MenuKey.REPORT_HEALTH.getCode());


        mineButton.setSubButtons(Lists.newArrayList(center, report));
        return menu;
    }

    public String create() {
        try {
            //String menuId = wxMpService.getMenuService().menuCreate(mobileUnBindMenu());
            //log.info("unbind menu ID:" + menuId);
            String menuId = wxMpService.getMenuService().menuCreate(defaultMenu());
            log.info("default menu ID:" + menuId);
        } catch (WxErrorException e) {
            log.error("create menu error", e);
            return "failed";
        }
        return "ok";
    }

    public void delete() {
        try {
            wxMpService.getMenuService().menuDelete();
        } catch (WxErrorException e) {
            log.error("delete menu error", e);
        }
    }
}
