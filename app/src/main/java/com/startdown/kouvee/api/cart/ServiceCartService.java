package com.startdown.kouvee.api.cart;

import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ServiceCart;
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

public interface ServiceCartService {
    String path = "api/cart/service";
    String pathForServicePrice = "api/service-price/available/animal-type";

    @GET(path+"/{id}")
    Call<BaseResponse<ServiceCart>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<ServiceCart>> get();

    @POST(path)
    Call<BaseResponse<ServiceCart>> store(@Query("id") Long id, @Query("total") int total);

    @PUT(path)
    Call<BaseResponse<ServiceCart>> update(@Query("id") Long id, @Query("total") int total);

    @DELETE(path)
    Call<BaseResponse<ServiceCart>> delete(@Query("id") Long id);

    @POST(path+"/animal")
    Call<BaseResponse<ServiceCart>> setAnimal(@Query("id") Long id);
    @POST(path+"/non-member")
    Call<BaseResponse<ServiceCart>> setNonCustomer(@Body UserRequest userRequest);
    @POST(path+"/to-transaction")
    Call<BaseResponse<ServiceTransaction>> checkout();

}
