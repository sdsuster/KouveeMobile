package com.startdown.kouvee.contracts.service_cart;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.presenters.AnimalTypePresenter;

import java.util.List;

public class ServiceCartContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void loadServicePriceByAnimalId(Long id, String keyword);
        void store(Long id, int total);
        void update(Long id, int total);
        void delete(Long id);
        void search(String keyword);
        void checkout();
    }
    public  interface View extends BaseView<Presenter>{
        default void onReady(BaseResponse<ServiceCart> list){};
        default void onStoreUpdateReady(BaseResponse<ServiceCart> response){};
        default void onDeleteReady(BaseResponse<ServiceCart> response){};
        default void onServicePriceLoaded(BaseResponse<List<ServicePrice>> response){}
        default void onCheckoutSuccess(){}
        void onError(String msg);
    }
}
