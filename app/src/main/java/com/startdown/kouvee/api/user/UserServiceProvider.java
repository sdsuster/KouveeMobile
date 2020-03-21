package com.startdown.kouvee.api.user;

import com.startdown.kouvee.api.base.BaseAPI;
import com.startdown.kouvee.api.user.UserService;

public class UserServiceProvider {
    private static UserService instance = BaseAPI.getRetrofit().create(UserService.class);
    private UserServiceProvider(){}
    public static UserService getService(){
        return instance;
    }
}
