package com.startdown.kouvee.contracts.service_price;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_price.ServicePriceRequest;
import com.startdown.kouvee.presenters.ServicePricePresenter;

import java.util.List;
public class ServicePriceContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(ServicePriceRequest servicePrice);
        void update(Long id, ServicePriceRequest servicePrice);
        void delete(Long id);
        void search(String keyword);
        void loadDataService();
        void loadDataAnimalType(Long idService);
        void loadDataAnimalSize(Long idService, Long idAnimalType);
    }
    public  interface View extends BaseView<ServicePricePresenter>{
        default void onReady(BaseResponse<List<ServicePrice>> list){};
        default void onStoreUpdateReady(BaseResponse<ServicePrice> response){};
        default void onDeleteReady(BaseResponse<ServicePrice> response){};
        default void onReadyAnimalType(BaseResponse<List<AnimalType>>list){};
        default void onReadyAnimalSize(BaseResponse<List<AnimalSize>>list){};
        default void onReadyService(BaseResponse<List<Service>>list){};
        void onError(String msg);
    }
}
