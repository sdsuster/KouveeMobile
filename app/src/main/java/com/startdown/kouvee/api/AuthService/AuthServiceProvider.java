package com.startdown.kouvee.api.AuthService;

import com.startdown.kouvee.api.base.BaseAPI;


public class AuthServiceProvider {
    private static AuthService instance = BaseAPI.getRetrofit().create(AuthService.class);
    private AuthServiceProvider(){}
    public static AuthService getService(){
        return instance;
    }
}
