package com.startdown.kouvee.contracts.product;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.presenters.ProductPresenter;

import java.util.List;

public class ProductContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(ProductRequest product);
        void update(Long id, ProductRequest product);
        void delete(Long id);
        void search(String keyword);
        void loadDataSupplier();
    }
    public  interface View extends BaseView<ProductPresenter>{
        default void onReady(BaseResponse<List<Product>> list){};
        default void onStoreUpdateReady(BaseResponse<Product> response){};
        default void onDeleteReady(BaseResponse<Product> response){};
        default void onReadySupplier(BaseResponse<List<Supplier>>list){};
        void onError(String msg);
    }
}
