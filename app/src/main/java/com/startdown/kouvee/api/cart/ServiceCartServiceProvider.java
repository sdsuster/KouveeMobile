package com.startdown.kouvee.api.cart;

import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.api.base.BaseAPI;

public class ServiceCartServiceProvider {
    private static ServiceCartService instance = BaseAPI.getRetrofit().create(ServiceCartService.class);
    private ServiceCartServiceProvider(){}
    public static ServiceCartService getService(){
        return instance;
    }
}

