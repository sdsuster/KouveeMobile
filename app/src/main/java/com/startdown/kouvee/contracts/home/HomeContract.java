package com.startdown.kouvee.contracts.home;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.presenters.HomePresenter;

import java.util.List;

public class HomeContract {
    public interface Presenter extends BasePresenter {
        void loadDataProduct();
        void loadDataService();
        void sortDataProduct(String sort);
    }
    public  interface View extends BaseView<HomePresenter> {
        default void onReadyProduct(BaseResponse<List<Product>> list){};
        default void onReadyService(BaseResponse<List<ServicePrice>> list){};
        void onError(String msg);
    }
}
