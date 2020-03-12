package com.pcl.healthism.dao.po;

import lombok.Data;

@Data
public class WxUserInfoPO {
    private long id;
    private String mpOpenId;
    private String userMobile; // 用户手机号
    private String nickName;
    private int sex;  //性别表示：1，2等数字. 0未知
    private String language;
    private String city;
    private String province;
    private String country;
    private String headImgUrl;
    private long subscribeTime;
    private String subscribeScene;
    /**
     * https://mp.weixin.qq.com/cgi-bin/announce?action=getannouncement&announce_id=11513156443eZYea&version=&lang=zh_CN
     * <pre>
     * 只有在将公众号绑定到微信开放平台帐号后，才会出现该字段。
     * 另外，在用户未关注公众号时，将不返回用户unionID信息。
     * 已关注的用户，开发者可使用“获取用户基本信息接口”获取unionID；
     * 未关注用户，开发者可使用“微信授权登录接口”并将scope参数设置为snsapi_userinfo，获取用户unionID
     * 微信会为每个用户绑定公众号分配一个独立的openId，但是可以通过unionId来判断该用户绑定了同一个服务商的
     * </pre>
     */
    private String unionId;
    private String remark;

    private long addTimestampMils;        //添加时间戳
    private long modTimestampMils;        //修改时间戳
}
