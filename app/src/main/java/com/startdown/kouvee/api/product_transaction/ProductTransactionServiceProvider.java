package com.startdown.kouvee.api.product_transaction;

import com.startdown.kouvee.api.base.BaseAPI;
import com.startdown.kouvee.api.product_transaction.ProductTransactionService;

public class ProductTransactionServiceProvider {
    private static ProductTransactionService instance = BaseAPI.getRetrofit().create(ProductTransactionService.class);
    private ProductTransactionServiceProvider(){}
    public static ProductTransactionService getService(){
        return instance;
    }
}

