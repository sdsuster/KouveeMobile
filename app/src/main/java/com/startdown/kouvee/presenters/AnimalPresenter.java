package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.animal.AnimalService;
import com.startdown.kouvee.api.animal.AnimalServiceProvider;
import com.startdown.kouvee.api.animal_size.AnimalSizeService;
import com.startdown.kouvee.api.animal_size.AnimalSizeServiceProvider;
import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.api.animal_type.AnimalTypeServiceProvider;
import com.startdown.kouvee.api.user.UserService;
import com.startdown.kouvee.api.user.UserServiceProvider;
import com.startdown.kouvee.contracts.animal.AnimalContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class AnimalPresenter implements AnimalContract.Presenter {
    AnimalService animalService = AnimalServiceProvider.getService();
    UserService userService = UserServiceProvider.getService();
    AnimalSizeService sizeService = AnimalSizeServiceProvider.getService();
    AnimalTypeService typeService = AnimalTypeServiceProvider.getService();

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
                    Log.d(TAG, "onResponse: "+response.body().getData());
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
        Log.d(TAG, "updateRequest: "+Animal);
        animalService.update(id, Animal).enqueue(new Callback<BaseResponse<Animal>>() {
            @Override
            public void onResponse(Call<BaseResponse<Animal>> call, Response<BaseResponse<Animal>> response) {
                if(response.isSuccessful()){
                    Log.d(TAG, "onResponse: "+response.body().getData());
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
    public void loadDataUser(){
        userService.getAll().enqueue(new Callback<BaseResponse<List<User>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<User>>> call, Response<BaseResponse<List<User>>> response) {
                if (response.isSuccessful()){
                    view.onReadyUser(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<User>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void loadDataAnimalSize(){
        sizeService.getAll().enqueue(new Callback<BaseResponse<List<AnimalSize>>>() {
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
    public void loadDataAnimalType(){
        typeService.getAll().enqueue(new Callback<BaseResponse<List<AnimalType>>>() {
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
