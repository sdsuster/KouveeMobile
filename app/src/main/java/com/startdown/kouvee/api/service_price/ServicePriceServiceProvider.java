package com.startdown.kouvee.api.service_price;


import com.startdown.kouvee.api.base.BaseAPI;

public class ServicePriceServiceProvider {
    private static ServicePriceService instance = BaseAPI.getRetrofit().create(ServicePriceService.class);
    private ServicePriceServiceProvider(){}
    public static ServicePriceService getService(){
        return instance;
    }
}
