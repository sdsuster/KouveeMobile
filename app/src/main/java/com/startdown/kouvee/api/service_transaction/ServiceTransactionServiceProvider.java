package com.startdown.kouvee.api.service_transaction;


import com.startdown.kouvee.api.base.BaseAPI;

public class ServiceTransactionServiceProvider {
    private static ServiceTransactionService instance = BaseAPI.getRetrofit().create(ServiceTransactionService.class);
    private ServiceTransactionServiceProvider(){}
    public static ServiceTransactionService getService(){
        return instance;
    }
}
