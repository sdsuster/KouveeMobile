package com.startdown.kouvee.presenters;

import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.api.animal_type.AnimalTypeServiceProvider;
import com.startdown.kouvee.contracts.animal_type.AnimalTypeContract;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AnimalTypePresenter implements AnimalTypeContract.Presenter {
    AnimalTypeService typeService = AnimalTypeServiceProvider.getService();

    AnimalTypeContract.View view;

    public AnimalTypePresenter(AnimalTypeContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        typeService.getAll().enqueue(new Callback<BaseResponse<List<AnimalType>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<AnimalType>>> call, Response<BaseResponse<List<AnimalType>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<AnimalType>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void store(AnimalTypeRequest animalType) {
        typeService.store(animalType).enqueue(new Callback<BaseResponse<AnimalType>>() {
            @Override
            public void onResponse(Call<BaseResponse<AnimalType>> call, Response<BaseResponse<AnimalType>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat item baru.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<AnimalType>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, AnimalTypeRequest animalType) {
        typeService.update(id, animalType).enqueue(new Callback<BaseResponse<AnimalType>>() {
            @Override
            public void onResponse(Call<BaseResponse<AnimalType>> call, Response<BaseResponse<AnimalType>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<AnimalType>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        typeService.delete(id).enqueue(new Callback<BaseResponse<AnimalType>>() {
            @Override
            public void onResponse(Call<BaseResponse<AnimalType>> call, Response<BaseResponse<AnimalType>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<AnimalType>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

        typeService.search(keyword).enqueue(new Callback<BaseResponse<List<AnimalType>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<AnimalType>>> call, Response<BaseResponse<List<AnimalType>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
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
