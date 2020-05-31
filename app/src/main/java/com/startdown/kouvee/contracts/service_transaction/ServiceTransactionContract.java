package com.startdown.kouvee.contracts.service_transaction;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service.ServiceRequest;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.presenters.ServiceTransactionPresenter;

import java.util.List;

import okhttp3.ResponseBody;

public class ServiceTransactionContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(ServiceRequest service);
        void update(Long id, ServiceRequest service);
        void delete(Long id);
        void search(String keyword);
        void loadDataAnimal();
        void next(Animal animal);
        void done(Long id);

        void next(Animal animal, UserRequest userRequest);
    }
    public  interface View extends BaseView<ServiceTransactionPresenter>{
        default void onReady(BaseResponse<List<ServiceTransaction>> list){}
        default void onStoreUpdateReady(BaseResponse<Service> response){}
        default void onDeleteReady(BaseResponse<Service> response){}
        default void onDoneReady(String msg){}
        default void onReadyAnimals(BaseResponse<List<Animal>> list){}
        default void onSubmitReady(BaseResponse<ServiceCart> cart){}
        void onError(String msg);
    }
}
