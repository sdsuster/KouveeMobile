package com.startdown.kouvee.api.animal_user;

import com.startdown.kouvee.api.base.BaseAPI;


public class AnimalUserServiceProvider {
    private static AnimalUserService instance = BaseAPI.getRetrofit().create(AnimalUserService.class);
    private AnimalUserServiceProvider(){}
    public static AnimalUserService getService(){
        return instance;
    }
}