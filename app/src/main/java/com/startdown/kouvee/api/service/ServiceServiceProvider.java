package com.startdown.kouvee.api.service;


import com.startdown.kouvee.api.animal_size.AnimalSizeService;
import com.startdown.kouvee.api.base.BaseAPI;
import com.startdown.kouvee.api.sample.SampleService;
import com.startdown.kouvee.models.service.Service;

public class ServiceServiceProvider {
    private static ServiceService instance = BaseAPI.getRetrofit().create(ServiceService.class);
    private ServiceServiceProvider(){}
    public static ServiceService getService(){
        return instance;
    }
}
