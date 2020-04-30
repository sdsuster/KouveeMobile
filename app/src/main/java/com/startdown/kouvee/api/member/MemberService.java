package com.startdown.kouvee.api.member;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service.ServiceRequest;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface MemberService {
    String path = "api/user";
    String changeRolePath = "api/admin/role";

    @GET(path+"/{id}")
    Call<BaseResponse<User>> getById(@Path("id") Long id);

    @GET(path+"/page/member")
    Call<BaseResponse<List<User>>> getAll();

    @POST(path)
    Call<BaseResponse<User>> store(@Body UserRequest request);

    @PUT(path+"/{id}")
    Call<BaseResponse<User>> update(@Path("id") Long id, @Body UserRequest request);

    @DELETE(path+"/{id}")
    Call<BaseResponse<User>> delete(@Path("id") Long id);

    @GET(path+"/member/{keyword}")
    Call<BaseResponse<List<User>>> search(@Path("keyword") String keyword);

    @PUT(changeRolePath+"/{id}/{role}")
    Call<BaseResponse<User>> changeRole(@Path("id") Long id, @Path("role") String role);
}
