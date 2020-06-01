package com.startdown.kouvee.presenters;

import android.net.Uri;
import android.util.Log;

import com.startdown.kouvee.api.AuthService.AuthService;
import com.startdown.kouvee.api.AuthService.AuthServiceProvider;
import com.startdown.kouvee.api.file.FileService;
import com.startdown.kouvee.api.file.FileServiceProvider;
import com.startdown.kouvee.api.user.UserService;
import com.startdown.kouvee.api.user.UserServiceProvider;
import com.startdown.kouvee.contracts.user.UserContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.ChangePasswordRequest;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class UserPresenter implements UserContract.Presenter {
    UserService userService = UserServiceProvider.getService();
    FileService fileService = FileServiceProvider.getService();
    AuthService authService = AuthServiceProvider.getService();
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
    public void loadDataMe() {
        authService.refresh().enqueue(new Callback<BaseResponse<User>>() {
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
    public void changePassword(ChangePasswordRequest request){
        userService.changePassword(request).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if(response.isSuccessful()){
                    try {
                        JSONObject jsonRes = new JSONObject(response.body().string());
                        Boolean result = jsonRes.getBoolean("data");
                        if(result){
                            view.onSuccess("Berhasil Ubah Password");
                        } else {
                            view.onError("Gagal Ubah Password");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }else {
                    view.onError("Gagal Ubah Password");
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void update(UserRequest User, Uri img) {
        userService.update(User).enqueue(new Callback<BaseResponse<User>>() {
            @Override
            public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {
                if(response.isSuccessful()){
                    Log.d(TAG, "onResponse: "+response.body().getData());
                    view.onStoreUpdateReady(response.body());
                    if(img == null){
                        view.onStoreUpdateReady(response.body());
                    }else{
                        File file = new File(img.getPath());
                        RequestBody reqFile = RequestBody.create(MediaType.parse("image/*"), file);
                        MultipartBody.Part body = MultipartBody.Part.createFormData("file", file.getName(), reqFile);
                        fileService.userImage(body).enqueue(new Callback<BaseResponse<com.startdown.kouvee.models.user.User>>() {
                            @Override
                            public void onResponse(Call<BaseResponse<com.startdown.kouvee.models.user.User>> call, Response<BaseResponse<com.startdown.kouvee.models.user.User>> response) {
                                if(response.isSuccessful()){view.onStoreUpdateReady(response.body());}else{
                                    view.onError("Gagal mengupload gambar profil");}
                            }

                            @Override
                            public void onFailure(Call<BaseResponse<com.startdown.kouvee.models.user.User>> call, Throwable t) {
                                view.onError("Gagal mengupload gambar profil");
                            }
                        });
                    }
                }else {
                    view.onError("Gagal mengubah profil");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void start() {
        loadData();
    }
}
