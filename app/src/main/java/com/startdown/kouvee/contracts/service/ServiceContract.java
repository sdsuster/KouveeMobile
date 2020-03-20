package com.startdown.kouvee.contracts.service;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service.ServiceRequest;
import com.startdown.kouvee.presenters.AnimalSizePresenter;
import com.startdown.kouvee.presenters.ServicePresenter;

import java.util.List;
public class ServiceContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(ServiceRequest service);
        void update(Long id, ServiceRequest service);
        void delete(Long id);
        void search(String keyword);
    }
    public  interface View extends BaseView<ServicePresenter>{
        default void onReady(BaseResponse<List<Service>> list){};
        default void onStoreUpdateReady(BaseResponse<Service> response){};
        default void onDeleteReady(BaseResponse<Service> response){}
        void onError(String msg);
    }
}
