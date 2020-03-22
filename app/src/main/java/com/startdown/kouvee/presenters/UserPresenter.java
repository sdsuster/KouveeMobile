package com.startdown.kouvee.presenters;

import com.startdown.kouvee.api.user.UserService;
import com.startdown.kouvee.api.user.UserServiceProvider;
import com.startdown.kouvee.contracts.user.UserContract;
import com.startdown.kouvee.contracts.user.UserContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserPresenter implements UserContract.Presenter {
    UserService userService = UserServiceProvider.getService();

    UserContract.View view;

    public UserPresenter(UserContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        userService.getAll().enqueue(new Callback<BaseResponse<List<User>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<User>>> call, Response<BaseResponse<List<User>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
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
    public void store(UserRequest User) {
        userService.store(User).enqueue(new Callback<BaseResponse<User>>() {
            @Override
            public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, UserRequest User) {
        userService.update(id, User).enqueue(new Callback<BaseResponse<User>>() {
            @Override
            public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        userService.delete(id).enqueue(new Callback<BaseResponse<User>>() {
            @Override
            public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

        userService.search(keyword).enqueue(new Callback<BaseResponse<List<User>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<User>>> call, Response<BaseResponse<List<User>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<User>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}
