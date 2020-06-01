package com.startdown.kouvee.api.file;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.user.User;

import java.util.Map;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;

public interface FileService {

    String path = "file/upload/image";

    @Multipart
    @POST(path+"/product/{id}")
    Call<BaseResponse<Product>> productImage(@Path("id") Long id, @Part MultipartBody.Part photo);

    @Multipart
    @POST(path+"/user")
    Call<BaseResponse<User>> userImage(@Part MultipartBody.Part photo);
}
