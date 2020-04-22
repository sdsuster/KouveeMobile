package com.startdown.kouvee.api.animal_type;

import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;



public interface AnimalTypeService {
    String path = "api/animal-type";
    String pathForServicePrice = "api/service-price/available/animal-type";

    @GET(path+"/{id}")
    Call<BaseResponse<AnimalType>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<AnimalType>>> getAll();

    @POST(path)
    Call<BaseResponse<AnimalType>> store(@Body AnimalTypeRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<AnimalType>> update(@Path("id") Long id, @Body AnimalTypeRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<AnimalType>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<AnimalType>>> search(@Path("keyword") String keyword);

    @GET(pathForServicePrice+"/{idService}")
    Call<BaseResponse<List<AnimalType>>> getAvailableAnimalType(@Path("idService") Long idService);

}

