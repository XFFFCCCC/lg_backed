package com.pcl.healthism.bussiness.common.service.user;

import cn.wildfirechat.common.ErrorCode;
import cn.wildfirechat.pojos.InputOutputUserInfo;
import cn.wildfirechat.sdk.RobotService;
import cn.wildfirechat.sdk.model.IMResult;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Nonnull;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


public class UserService {
    private static Logger logger = LoggerFactory.getLogger(UserService.class);
    private static ListeningExecutorService executorService = MoreExecutors
            .listeningDecorator(Executors.newFixedThreadPool(2));

    private static LoadingCache<String, User> users = CacheBuilder.newBuilder()
            .maximumSize(1000)
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .build(new CacheLoader<String, User>() {
                public User load(@Nonnull String key) {
                    return innerGetUser(key);
                }

                @Override
                public ListenableFuture<User> reload(String key, User oldValue) throws Exception {
                    return executorService.submit(() -> {
                        User user = innerGetUser(key);
                        if (user == User.NONE) {
                            return oldValue;
                        }
                        return user;
                    });
                }
            });

    public static User getUser(String userId) {
        try {
            return users.get(userId);
        } catch (ExecutionException e) {
            logger.error("load user failed,userId={}", userId, e);
            return new User(userId);
        }
    }

    private static User innerGetUser(String userId) {
        try {
            IMResult<InputOutputUserInfo> userInfoIMResult = RobotService.getUserInfo(userId);
            if (userInfoIMResult.getErrorCode() == ErrorCode.ERROR_CODE_SUCCESS) {
                InputOutputUserInfo result = userInfoIMResult.getResult();
                User user = new User();
                user.setUserId(result.getUserId());
                user.setUserName(result.getName());
                user.setMobile(result.getMobile());
                return user;
            }
        } catch (Exception e) {
            logger.error("get user info from im server error", e);
        }
        return new User(userId);
    }
}
