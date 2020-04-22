package com.startdown.kouvee.api.service_price;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_price.ServicePriceRequest;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;


import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ServicePriceService {
    String path = "api/service-price";

    @GET(path+"/{id}")
    Call<BaseResponse<ServicePrice>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<ServicePrice>>> getAll();

    @POST(path)
    Call<BaseResponse<ServicePrice>> store(@Body ServicePriceRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<ServicePrice>> update(@Path("id") Long id, @Body ServicePriceRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<ServicePrice>> delete(@Path("id") Long id);

    @GET(path+"/animal/{id}")
    Call<BaseResponse<List<ServicePrice>>> searchByAnimalId(@Path("id") Long id, @Query("keyword") String keyword);
    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<ServicePrice>>> search(@Path("keyword") String keyword);
}
