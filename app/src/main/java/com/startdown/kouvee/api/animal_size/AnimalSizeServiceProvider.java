package com.startdown.kouvee.api.animal_size;

import com.startdown.kouvee.api.base.BaseAPI;
import com.startdown.kouvee.api.sample.SampleService;


public class AnimalSizeServiceProvider {
    private static AnimalSizeService instance = BaseAPI.getRetrofit().create(AnimalSizeService.class);
    private AnimalSizeServiceProvider(){}
    public static AnimalSizeService getService(){
        return instance;
    }
}
