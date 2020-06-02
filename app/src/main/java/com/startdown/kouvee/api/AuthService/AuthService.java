package com.startdown.kouvee.api.AuthService;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface AuthService {


    String path = "auth";

    @POST(path)
    Call<BaseResponse<User>> login(@Body UserRequest user);
    @GET(path)
    Call<BaseResponse<User>> refresh();
    @POST(path+"/register")
    Call<BaseResponse<User>> register(@Body UserRequest user);
    @POST(path+"/messaging")
    Call<BaseResponse<User>> sendToken(@Query("token") String token);
    @DELETE(path+"/messaging")
    Call<BaseResponse<User>> deleteToken(@Query("token") String token);


}
