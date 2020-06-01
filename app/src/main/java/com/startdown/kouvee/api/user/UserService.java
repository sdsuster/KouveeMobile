package com.startdown.kouvee.api.user;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.ChangePasswordRequest;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface UserService {
    String path = "api/user";

    @GET(path+"/{id}")
    Call<BaseResponse<User>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<User>>> getAll();

    @POST(path)
    Call<BaseResponse<User>> store(@Body UserRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<User>> update(@Path("id") Long id, @Body UserRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<User>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<User>>> search(@Path("keyword") String keyword);

    @PUT(path+"/password")
    Call<ResponseBody> changePassword(@Body ChangePasswordRequest request);

    @PUT(path)
    Call<BaseResponse<User>> update(@Body UserRequest request);
}
