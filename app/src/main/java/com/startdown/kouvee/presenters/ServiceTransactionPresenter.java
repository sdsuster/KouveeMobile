package com.startdown.kouvee.presenters;


import com.startdown.kouvee.api.animal.AnimalService;
import com.startdown.kouvee.api.animal.AnimalServiceProvider;
import com.startdown.kouvee.api.cart.ServiceCartService;
import com.startdown.kouvee.api.cart.ServiceCartServiceProvider;
import com.startdown.kouvee.api.service_transaction.ServiceTransactionService;
import com.startdown.kouvee.api.service_transaction.ServiceTransactionServiceProvider;
import com.startdown.kouvee.contracts.service_transaction.ServiceTransactionContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service.ServiceRequest;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.models.user.UserRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ServiceTransactionPresenter implements ServiceTransactionContract.Presenter {
    ServiceTransactionService serviceTransactionService = ServiceTransactionServiceProvider.getService();
    AnimalService animalService = AnimalServiceProvider.getService();
    ServiceCartService serviceCartService = ServiceCartServiceProvider.getService();

    ServiceTransactionContract.View view;

    public ServiceTransactionPresenter(ServiceTransactionContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        serviceTransactionService.getAll().enqueue(new Callback<BaseResponse<List<ServiceTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServiceTransaction>>> call, Response<BaseResponse<List<ServiceTransaction>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServiceTransaction>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void store(ServiceRequest service) {
        serviceTransactionService.store(service).enqueue(new Callback<BaseResponse<Service>>() {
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
        serviceTransactionService.update(id, service).enqueue(new Callback<BaseResponse<Service>>() {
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
        serviceTransactionService.delete(id).enqueue(new Callback<BaseResponse<Service>>() {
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
    public void done(Long id) {
        serviceTransactionService.done(id).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if(response.isSuccessful()){
                    try {
                        JSONObject jsonRes = new JSONObject(response.body().string());
                        Boolean result = jsonRes.getBoolean("data");
                        if(result){
                            view.onDoneReady("Berhasil Ubah Status");
                        } else {
                            view.onError("Gagal Ubah Status");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }else {
                    view.onError("Gagal Ubah Status");
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {
        serviceTransactionService.search(keyword).enqueue(new Callback<BaseResponse<List<ServiceTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServiceTransaction>>> call, Response<BaseResponse<List<ServiceTransaction>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServiceTransaction>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void loadDataAnimal() {

        animalService.getAll().enqueue(new Callback<BaseResponse<List<Animal>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Animal>>> call, Response<BaseResponse<List<Animal>>> response) {
                if (response.isSuccessful()){
                    view.onReadyAnimals(response.body());
                }else {
                    view.onError("Gagal menarik data hewan.");
                }

            }

            @Override
            public void onFailure(Call<BaseResponse<List<Animal>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }



    @Override
    public void next(Animal animal) {

        serviceCartService.setAnimal(animal.getId()).enqueue(new Callback<BaseResponse<ServiceCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServiceCart>> call, Response<BaseResponse<ServiceCart>> response) {
                if (response.isSuccessful()){
                    view.onSubmitReady(response.body());
                }else {
                    view.onError("Gagal menyimpan data hewan.");
                }

            }

            @Override
            public void onFailure(Call<BaseResponse<ServiceCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void next(Animal animal, UserRequest userRequest) {

        serviceCartService.setAnimal(animal.getId()).enqueue(new Callback<BaseResponse<ServiceCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ServiceCart>> call, Response<BaseResponse<ServiceCart>> response) {
                if (response.isSuccessful()){
                    serviceCartService.setNonCustomer(userRequest).enqueue(new Callback<BaseResponse<ServiceCart>>() {
                        @Override
                        public void onResponse(Call<BaseResponse<ServiceCart>> call, Response<BaseResponse<ServiceCart>> response) {
                            if(response.isSuccessful()){
                                view.onSubmitReady(response.body());
                            }else
                                view.onError("Gagal menyimpan data hewan.");
                        }

                        @Override
                        public void onFailure(Call<BaseResponse<ServiceCart>> call, Throwable t) {
                            view.onError(t.getLocalizedMessage());

                        }
                    });
                }else {
                    view.onError("Gagal menyimpan data hewan.");
                }

            }

            @Override
            public void onFailure(Call<BaseResponse<ServiceCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }


    @Override
    public void start() {
        loadData();
    }
}


