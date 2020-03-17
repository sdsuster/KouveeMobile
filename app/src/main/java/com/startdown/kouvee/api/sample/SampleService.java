package com.startdown.kouvee.api.sample;

import com.startdown.kouvee.api.base.BaseService;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.people.People;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface SampleService  {


    String path = "api/animal-size";

    @GET(path+"/{id}")
    Call<BaseResponse<AnimalSize>> getById(@Path("id") Long id);

    @GET(path)
    Call<BaseResponse<List<AnimalSize>>> getAll();


}
