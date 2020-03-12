package com.pcl.healthism.bussiness.common.service.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String userId;
    private String userName = "";
    private String mobile = "";

    /**
     * 未获取到用户信息，或不存在的用户信息使用NONE表示
     */
    public final static User NONE = new User("-1314520");

    public User(String userId) {
        this.userId = userId;
    }
}
