package com.startdown.kouvee.api.product;

import com.startdown.kouvee.api.base.BaseAPI;
import com.startdown.kouvee.models.product.Product;

public class ProductServiceProvider {
    private static ProductService instance = BaseAPI.getRetrofit().create(ProductService.class);
    private ProductServiceProvider(){}
    public static ProductService getService(){
        return instance;
    }
}
