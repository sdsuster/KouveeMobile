package com.startdown.kouvee.api.animal_size;

import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface AnimalSizeService {
    String path = "api/animal-size";
    String pathForServicePrice = "api/service-price/available/animal-size";

    @GET(path+"/{id}")
    Call<BaseResponse<AnimalSize>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<AnimalSize>>> getAll();

    @POST(path)
    Call<BaseResponse<AnimalSize>> store(@Body AnimalSizeRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<AnimalSize>> update(@Path("id") Long id, @Body AnimalSizeRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<AnimalSize>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<AnimalSize>>> search(@Path("keyword") String keyword);

    @GET(pathForServicePrice+"/{idService}/{idAnimaltype}")
    Call<BaseResponse<List<AnimalSize>>> getAvailableAnymalSize(@Path("idService") Long idService, @Path("idAnimalType") Long idAnimalType);
}
