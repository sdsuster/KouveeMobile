package com.startdown.kouvee.api.product_transaction;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;


import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ProductTransactionService {
    String path = "api/transaction/product";

    @GET(path+"/{id}")
    Call<BaseResponse<Product>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<ProductTransaction>>> getAll();

    @POST(path)
    Call<BaseResponse<Product>> store(@Body ProductRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<Product>> update(@Path("id") Long id, @Body ProductRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<Product>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<ProductTransaction>>> search(@Path("keyword") String keyword);

    @GET(path+"/history")
    Call<BaseResponse<List<ProductTransaction>>> getByDate(@Query("start") String start, @Query("end") String end);
}


