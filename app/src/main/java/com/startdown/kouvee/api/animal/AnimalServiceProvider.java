package com.startdown.kouvee.api.animal;

import com.startdown.kouvee.api.base.BaseAPI;


public class AnimalServiceProvider {
    private static AnimalService instance = BaseAPI.getRetrofit().create(AnimalService.class);
    private AnimalServiceProvider(){}
    public static AnimalService getService(){
        return instance;
    }
}