package com.startdown.kouvee.contracts.product_cart;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ProductCart;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.service_price.ServicePrice;


import java.util.List;
public class ProductCartContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void loadProduct(String keyword);
        void store(Long id, int total);
        void update(Long id, int total);
        void delete(Long id);
        void search(String keyword);
        void checkout();
    }
    public  interface View extends BaseView<Presenter>{
        default void onReady(BaseResponse<ProductCart> list){};
        default void onStoreUpdateReady(BaseResponse<ProductCart> response){};
        default void onDeleteReady(BaseResponse<ProductCart> response){};
        default void onProductLoaded(BaseResponse<List<Product>> response){}
        default void onCheckoutSuccess(){}
        void onError(String msg);

    }
    }
