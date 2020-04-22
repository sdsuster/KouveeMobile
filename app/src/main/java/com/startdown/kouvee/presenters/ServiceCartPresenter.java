package com.startdown.kouvee.presenters;

import com.startdown.kouvee.api.animal_type.AnimalTypeServiceProvider;
import com.startdown.kouvee.api.cart.ServiceCartService;
import com.startdown.kouvee.api.cart.ServiceCartServiceProvider;
import com.startdown.kouvee.api.service_price.ServicePriceService;
import com.startdown.kouvee.api.service_price.ServicePriceServiceProvider;
import com.startdown.kouvee.contracts.animal_type.AnimalTypeContract;
import com.startdown.kouvee.contracts.service_cart.ServiceCartContract;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ServiceCartPresenter implements ServiceCartContract.Presenter {
    ServiceCartService serviceCartService = ServiceCartServiceProvider.getService();
    ServicePriceService servicePriceService = ServicePriceServiceProvider.getService();

    ServiceCartContract.View view;

    public ServiceCartPresenter(ServiceCartContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        serviceCartService.get().enqueue(new Callback<BaseResponse<ServiceCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServiceCart>> call, Response<BaseResponse<ServiceCart>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServiceCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void loadServicePriceByAnimalId(Long id, String keyword) {
        servicePriceService.searchByAnimalId(id, keyword).enqueue(new Callback<BaseResponse<List<ServicePrice>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServicePrice>>> call, Response<BaseResponse<List<ServicePrice>>> response) {
                if(response.isSuccessful()){
                    view.onServicePriceLoaded(response.body());
                }else {
                    view.onError("Gagal menarik data harga layanan.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServicePrice>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void store(Long id, int total) {
        serviceCartService.store(id, total).enqueue(new Callback<BaseResponse<ServiceCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServiceCart>> call, Response<BaseResponse<ServiceCart>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat item baru.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServiceCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, int total) {
        serviceCartService.update(id, total).enqueue(new Callback<BaseResponse<ServiceCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServiceCart>> call, Response<BaseResponse<ServiceCart>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServiceCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        serviceCartService.delete(id).enqueue(new Callback<BaseResponse<ServiceCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServiceCart>> call, Response<BaseResponse<ServiceCart>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServiceCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

//        serviceCartService.search(keyword).enqueue(new Callback<BaseResponse<List<AnimalType>>>() {
//            @Override
//            public void onResponse(Call<BaseResponse<List<AnimalType>>> call, Response<BaseResponse<List<AnimalType>>> response) {
//                if (response.isSuccessful()){
//                    view.onReady(response.body());
//                }else {
//                    view.onError("Gagal menarik data.");
//                }
//            }
//
//            @Override
//            public void onFailure(Call<BaseResponse<List<AnimalType>>> call, Throwable t) {
//                view.onError(t.getLocalizedMessage());
//
//            }
//        });
    }

    @Override
    public void checkout() {
        serviceCartService.checkout().enqueue(new Callback<BaseResponse<ServiceTransaction>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServiceTransaction>> call, Response<BaseResponse<ServiceTransaction>> response) {
                if(response.isSuccessful()){
                    view.onCheckoutSuccess();
                }else {
                    view.onError("Gagal melakukan checkout.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ServiceTransaction>> call, Throwable t) {
                view.onError(t.getMessage());
            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}
