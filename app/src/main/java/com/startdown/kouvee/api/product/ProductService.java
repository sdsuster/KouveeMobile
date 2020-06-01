package com.startdown.kouvee.api.product;

import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ProductService {
    String path = "api/product";

    @GET(path+"/{id}")
    Call<BaseResponse<Product>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<Product>>> getAll();

    @GET(path+"/minimum")
    Call<BaseResponse<List<Product>>> getMinimum();

    @POST(path)
    Call<BaseResponse<Product>> store(@Body ProductRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<Product>> update(@Path("id") Long id, @Body ProductRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<Product>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<Product>>> search(@Path("keyword") String keyword);

    @GET("api/product/supplier/page")
    Call<BaseResponse<List<Product>>> getProductBySupplier(@Query("supplier") Long supplier);

    @GET(path+"/page")
    Call<BaseResponse<List<Product>>> getAllSorting(@Query("sortBy") String sortBy,  @Query("orderBy") String orderBy);
}
