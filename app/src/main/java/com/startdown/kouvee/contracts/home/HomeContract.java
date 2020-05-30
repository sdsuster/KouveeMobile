package com.startdown.kouvee.contracts.home;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.presenters.HomePresenter;

import java.util.List;

public class HomeContract {
    public interface Presenter extends BasePresenter {
        void loadDataProduct();
    }
    public  interface View extends BaseView<HomePresenter> {
        default void onReady(BaseResponse<List<Product>> list){};
        void onError(String msg);
    }
}
