package com.startdown.kouvee.api.supplier;

import com.startdown.kouvee.api.base.BaseAPI;


public class SupplierServiceProvider {
    private static SupplierService instance = BaseAPI.getRetrofit().create(SupplierService.class);
    private SupplierServiceProvider(){}
    public static SupplierService getService(){
        return instance;
    }
}
