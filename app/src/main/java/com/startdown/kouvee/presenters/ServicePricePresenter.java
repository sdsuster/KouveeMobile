package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.animal_size.AnimalSizeService;
import com.startdown.kouvee.api.animal_size.AnimalSizeServiceProvider;
import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.api.animal_type.AnimalTypeServiceProvider;
import com.startdown.kouvee.api.service.ServiceService;
import com.startdown.kouvee.api.service.ServiceServiceProvider;
import com.startdown.kouvee.api.service_price.ServicePriceService;
import com.startdown.kouvee.api.service_price.ServicePriceServiceProvider;
import com.startdown.kouvee.contracts.service_price.ServicePriceContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_price.ServicePriceRequest;


import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class ServicePricePresenter implements ServicePriceContract.Presenter {
    ServicePriceService servicePriceService = ServicePriceServiceProvider.getService();
    ServiceService serviceService = ServiceServiceProvider.getService();
    AnimalSizeService sizeService = AnimalSizeServiceProvider.getService();
    AnimalTypeService typeService = AnimalTypeServiceProvider.getService();

    ServicePriceContract.View view;

    public ServicePricePresenter(ServicePriceContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        servicePriceService.getAll().enqueue(new Callback<BaseResponse<List<ServicePrice>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServicePrice>>> call, Response<BaseResponse<List<ServicePrice>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServicePrice>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void store(ServicePriceRequest ServicePrice) {
        servicePriceService.store(ServicePrice).enqueue(new Callback<BaseResponse<ServicePrice>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServicePrice>> call, Response<BaseResponse<ServicePrice>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServicePrice>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, ServicePriceRequest ServicePrize) {
        servicePriceService.update(id, ServicePrize).enqueue(new Callback<BaseResponse<ServicePrice>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServicePrice>> call, Response<BaseResponse<ServicePrice>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServicePrice>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        servicePriceService.delete(id).enqueue(new Callback<BaseResponse<ServicePrice>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServicePrice>> call, Response<BaseResponse<ServicePrice>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServicePrice>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

        servicePriceService.search(keyword).enqueue(new Callback<BaseResponse<List<ServicePrice>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServicePrice>>> call, Response<BaseResponse<List<ServicePrice>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServicePrice>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void loadDataService(){
        serviceService.getAll().enqueue(new Callback<BaseResponse<List<Service>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Service>>> call, Response<BaseResponse<List<Service>>> response) {
                if (response.isSuccessful()){
                    view.onReadyService(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Service>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void loadDataAnimalSize(Long idService, Long idAnimalType){
        sizeService.getAvailableAnimalSize(idService,idAnimalType).enqueue(new Callback<BaseResponse<List<AnimalSize>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<AnimalSize>>> call, Response<BaseResponse<List<AnimalSize>>> response) {
                if (response.isSuccessful()){
                    view.onReadyAnimalSize(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<AnimalSize>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void loadDataAnimalType(Long idService){
        typeService.getAvailableAnimalType(idService).enqueue(new Callback<BaseResponse<List<AnimalType>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<AnimalType>>> call, Response<BaseResponse<List<AnimalType>>> response) {
                if (response.isSuccessful()){
                    view.onReadyAnimalType(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<AnimalType>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}



