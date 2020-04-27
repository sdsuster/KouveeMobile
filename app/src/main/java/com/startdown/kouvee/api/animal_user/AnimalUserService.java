package com.startdown.kouvee.api.animal_user;

import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AnimalUserService {
    String path = "api/user/animal";

    @GET(path+"/{id}")
    Call<BaseResponse<Animal>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<Animal>>> getAll();

    @POST(path)
    Call<BaseResponse<Animal>> store(@Body AnimalRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<Animal>> update(@Path("id") Long id, @Body AnimalRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<Animal>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<Animal>>> search(@Path("keyword") String keyword);
}