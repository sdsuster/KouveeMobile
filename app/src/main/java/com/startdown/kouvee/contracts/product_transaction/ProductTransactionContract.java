package com.startdown.kouvee.contracts.product_transaction;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ProductCart;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;
import com.startdown.kouvee.models.service.ServiceRequest;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.presenters.ProductTransactionPresenter;

import java.util.List;
public class ProductTransactionContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(ProductRequest service);
        void update(Long id, ProductRequest service);
        void delete(Long id);
        void search(String keyword);
//        void next(Product product);
//
//        void next(Product product, UserRequest userRequest);
    }
    public  interface View extends BaseView<ProductTransactionPresenter>{
        default void onReady(BaseResponse<List<ProductTransaction>> list){}
        default void onStoreUpdateReady(BaseResponse<Product> response){}
        default void onDeleteReady(BaseResponse<Product> response){}
//        default void onReadyAnimals(BaseResponse<List<Product>> list){}
//        default void onSubmitReady(BaseResponse<ProductCart> cart){}
        void onError(String msg);
    }
}

