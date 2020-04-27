package com.startdown.kouvee.api.cart;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ProductCart;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.models.user.UserRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
public interface ProductCartService {
    String path = "api/cart/product";
    String pathForServicePrice = "api/service-price/available/animal-type";

    @GET(path+"/{id}")
    Call<BaseResponse<ProductCart>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<ProductCart>> get();

    @POST(path)
    Call<BaseResponse<ProductCart>> store(@Query("id") Long id, @Query("total") int total);

    @PUT(path)
    Call<BaseResponse<ProductCart>> update(@Query("id") Long id, @Query("total") int total);

    @DELETE(path)
    Call<BaseResponse<ProductCart>> delete(@Query("id") Long id);

    @POST(path+"/animal")
    Call<BaseResponse<ProductCart>> setAnimal(@Query("id") Long id);
    @POST(path+"/non-member")
    Call<BaseResponse<ProductCart>> setNonCustomer(@Body UserRequest userRequest);
    @POST(path+"/to-transaction")
    Call<BaseResponse<ProductTransaction>> checkout();

}



