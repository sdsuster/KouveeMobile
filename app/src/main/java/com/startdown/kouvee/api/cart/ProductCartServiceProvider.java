package com.startdown.kouvee.api.cart;

import com.startdown.kouvee.api.base.BaseAPI;
import com.startdown.kouvee.models.product.Product;

public class ProductCartServiceProvider {
    private static ProductCartService instance = BaseAPI.getRetrofit().create(ProductCartService.class);
    private ProductCartServiceProvider(){}
    public static ProductCartService getService(){
        return instance;
    }
}
