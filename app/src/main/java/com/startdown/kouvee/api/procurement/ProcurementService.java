package com.startdown.kouvee.api.procurement;

import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.procurement.DetailProcurementRequest;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.procurement.ProcurementRequest;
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
    String pathDetail = "api/detail-procurement";

    @GET(path+"/{id}")
    Call<BaseResponse<Procurement>> getById(@Path("id") Long id);

    @PUT(path+"/done/{id}")
    Call<BaseResponse<Procurement>> verifyProcurement(@Path("id") Long id);

    @PUT(path+"/confirm/{id}")
    Call<BaseResponse<Procurement>> confirmProcurement(@Path("id") Long id);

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

    @POST(pathDetail)
    Call<BaseResponse<DetailProcurement>> storeDetail(@Body DetailProcurementRequest request);

    @PUT(pathDetail+"/{id}")
    Call<BaseResponse<DetailProcurement>> updateDetail(@Path("id") Long id,@Body DetailProcurementRequest request);

    @DELETE(pathDetail+"/{id}")
    Call<BaseResponse<DetailProcurement>> deleteDetail(@Path("id") Long id);
}
