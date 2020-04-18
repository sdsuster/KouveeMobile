package com.startdown.kouvee.api.procurement;

import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.procurement.ProcurementRequest;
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

public interface ProcurementService {
    String path = "api/procurement";

    @GET(path+"/{id}")
    Call<BaseResponse<Procurement>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<Procurement>>> getAll();

    @POST(path)
    Call<BaseResponse<Procurement>> store(@Body ProcurementRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<Procurement>> update(@Path("id") Long id, @Body ProcurementRequest request);
    @DELETE(path+"/{id}")
    Call<BaseResponse<Procurement>> delete(@Path("id") Long id);

    @GET(path+"/search/{keyword}")
    Call<BaseResponse<List<Procurement>>> search(@Path("keyword") String keyword);
}
