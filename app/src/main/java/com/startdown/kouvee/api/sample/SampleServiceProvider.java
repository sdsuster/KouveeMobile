package com.startdown.kouvee.api.sample;

import com.startdown.kouvee.api.base.BaseAPI;


public class SampleServiceProvider {
    private static SampleService instance = BaseAPI.getRetrofit().create(SampleService.class);
    private SampleServiceProvider(){}
    public static SampleService getService(){
        return instance;
    }
}
