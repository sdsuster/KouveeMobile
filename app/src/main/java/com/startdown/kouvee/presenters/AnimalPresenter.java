package com.startdown.kouvee.presenters;

import com.startdown.kouvee.api.animal.AnimalService;
import com.startdown.kouvee.api.animal.AnimalServiceProvider;
import com.startdown.kouvee.api.product.ProductService;
import com.startdown.kouvee.api.product.ProductServiceProvider;
import com.startdown.kouvee.contracts.animal.AnimalContract;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AnimalPresenter implements AnimalContract.Presenter {
    AnimalService animalService = AnimalServiceProvider.getService();

    AnimalContract.View view;

    public AnimalPresenter(AnimalContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        animalService.getAll().enqueue(new Callback<BaseResponse<List<Animal>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Animal>>> call, Response<BaseResponse<List<Animal>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Animal>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void store(AnimalRequest Animal) {
        animalService.store(Animal).enqueue(new Callback<BaseResponse<Animal>>() {
            @Override
            public void onResponse(Call<BaseResponse<Animal>> call, Response<BaseResponse<Animal>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Animal>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, AnimalRequest Animal) {
        animalService.update(id, Animal).enqueue(new Callback<BaseResponse<Animal>>() {
            @Override
            public void onResponse(Call<BaseResponse<Animal>> call, Response<BaseResponse<Animal>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Animal>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        animalService.delete(id).enqueue(new Callback<BaseResponse<Animal>>() {
            @Override
            public void onResponse(Call<BaseResponse<Animal>> call, Response<BaseResponse<Animal>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Animal>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

        animalService.search(keyword).enqueue(new Callback<BaseResponse<List<Animal>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Animal>>> call, Response<BaseResponse<List<Animal>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Animal>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}
