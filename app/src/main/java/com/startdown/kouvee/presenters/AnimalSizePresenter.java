package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.animal_size.AnimalSizeService;
import com.startdown.kouvee.api.animal_size.AnimalSizeServiceProvider;
import com.startdown.kouvee.contracts.animal_size.AnimalSizeContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class AnimalSizePresenter implements AnimalSizeContract.Presenter {
    AnimalSizeService sizeService = AnimalSizeServiceProvider.getService();

    AnimalSizeContract.View view;

    public AnimalSizePresenter(AnimalSizeContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        sizeService.getAll().enqueue(new Callback<BaseResponse<List<AnimalSize>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<AnimalSize>>> call, Response<BaseResponse<List<AnimalSize>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<AnimalSize>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void store(AnimalSizeRequest animalSize) {
        sizeService.store(animalSize).enqueue(new Callback<BaseResponse<AnimalSize>>() {
            @Override
            public void onResponse(Call<BaseResponse<AnimalSize>> call, Response<BaseResponse<AnimalSize>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat item baru.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<AnimalSize>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, AnimalSizeRequest animalSize) {
        sizeService.update(id, animalSize).enqueue(new Callback<BaseResponse<AnimalSize>>() {
            @Override
            public void onResponse(Call<BaseResponse<AnimalSize>> call, Response<BaseResponse<AnimalSize>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<AnimalSize>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        sizeService.delete(id).enqueue(new Callback<BaseResponse<AnimalSize>>() {
            @Override
            public void onResponse(Call<BaseResponse<AnimalSize>> call, Response<BaseResponse<AnimalSize>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<AnimalSize>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

        sizeService.search(keyword).enqueue(new Callback<BaseResponse<List<AnimalSize>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<AnimalSize>>> call, Response<BaseResponse<List<AnimalSize>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<AnimalSize>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}
