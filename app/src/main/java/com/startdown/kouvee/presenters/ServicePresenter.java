package com.startdown.kouvee.presenters;


import com.startdown.kouvee.api.service.ServiceService;
import com.startdown.kouvee.api.service.ServiceServiceProvider;
import com.startdown.kouvee.contracts.service.ServiceContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service.ServiceRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class ServicePresenter implements ServiceContract.Presenter {
    ServiceService serviceService = ServiceServiceProvider.getService();

    ServiceContract.View view;

    public ServicePresenter(ServiceContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        serviceService.getAll().enqueue(new Callback<BaseResponse<List<Service>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Service>>> call, Response<BaseResponse<List<Service>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Service>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void store(ServiceRequest service) {
        serviceService.store(service).enqueue(new Callback<BaseResponse<Service>>() {
            @Override
            public void onResponse(Call<BaseResponse<Service>> call, Response<BaseResponse<Service>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat item baru.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Service>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, ServiceRequest service) {
        serviceService.update(id, service).enqueue(new Callback<BaseResponse<Service>>() {
            @Override
            public void onResponse(Call<BaseResponse<Service>> call, Response<BaseResponse<Service>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Service>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        serviceService.delete(id).enqueue(new Callback<BaseResponse<Service>>() {
            @Override
            public void onResponse(Call<BaseResponse<Service>> call, Response<BaseResponse<Service>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Service>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {
        serviceService.search(keyword).enqueue(new Callback<BaseResponse<List<Service>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Service>>> call, Response<BaseResponse<List<Service>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Service>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}


