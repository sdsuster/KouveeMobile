package com.startdown.kouvee.api.supplier;

import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.supplier.SupplierRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface SupplierService {
    String path = "api/supplier";

    @GET(path+"/{id}")
    Call<BaseResponse<Supplier>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<Supplier>>> getAll();

    @POST(path)
    Call<BaseResponse<Supplier>> store(@Body SupplierRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<Supplier>> update(@Path("id") Long id, @Body SupplierRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<Supplier>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<Supplier>>> search(@Path("keyword") String keyword);
}
