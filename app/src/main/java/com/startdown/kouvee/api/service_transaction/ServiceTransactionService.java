package com.startdown.kouvee.api.service_transaction;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service.ServiceRequest;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ServiceTransactionService {
    String path = "api/transaction/service";

    @GET(path+"/{id}")
    Call<BaseResponse<Service>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<ServiceTransaction>>> getAll();

    @POST(path)
    Call<BaseResponse<Service>> store(@Body ServiceRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<Service>> update(@Path("id") Long id, @Body ServiceRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<Service>> delete(@Path("id") Long id);

    @PUT(path+"/done/{id}")
    Call<ResponseBody> done(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<ServiceTransaction>>> search(@Path("keyword") String keyword);

    @GET(path+"/history")
    Call<BaseResponse<List<ServiceTransaction>>> getByDate(@Query("start") String start, @Query("end") String end);

    @GET(path+"/user")
    Call<BaseResponse<List<ServiceTransaction>>> getByUser();
}
