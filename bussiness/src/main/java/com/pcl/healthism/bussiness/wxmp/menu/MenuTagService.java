package com.pcl.healthism.bussiness.wxmp.menu;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.tag.WxUserTag;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Slf4j
@Service
public class MenuTagService {
    private final WxMpService wxMpService;
    private Map<String, WxUserTag> tagMap;

//    @PostConstruct
//    private void init() {
//        List<WxUserTag> userTags = safelyGet();
//        tagMap = userTags.stream().collect(Collectors.toMap(l -> l.getName(), l -> l));
//        createTag();
//        log.info("get tags:{}", tagMap);
//    }

    public boolean tagUser(String openId, String tagKey) {
        WxUserTag tag = get(tagKey);
        if (tag == null) {
            return false;
        }
        try {
            return wxMpService.getUserTagService().batchTagging(tag.getId(), new String[]{openId});
        } catch (WxErrorException e) {
            log.error("tag user error, tagkey={}, openId={}", tagKey, openId, e);
            return false;
        }
    }

    public WxUserTag get(String name) {
        return tagMap.get(name);
    }

    private void createTag() {
        try {
            for(UserMenuTag tag: UserMenuTag.values()) {
                if (!tagMap.containsKey(tag.getTag())) {
                    WxUserTag userTag = wxMpService.getUserTagService().tagCreate(tag.getTag());
                    tagMap.put(tag.getTag(), userTag);
                }
            }
        } catch (WxErrorException e) {
            log.error("create tag error", e);
        }
    }

    private void deleteTags(List<WxUserTag> tags) {
        for (WxUserTag tag: tags) {
            try {
                //系统标签不删除
                if (tag.getName().equals("星标组")) {
                    continue;
                }
                wxMpService.getUserTagService().tagDelete(tag.getId());
            } catch (WxErrorException e) {
                log.error("delete tag error", e);
            }
        }
    }

    private List<WxUserTag> safelyGet() {
        try {
            return wxMpService.getUserTagService().tagGet();
        } catch (WxErrorException e) {
            log.error("get user tag error", e);
        }
        return Collections.emptyList();
    }
}
