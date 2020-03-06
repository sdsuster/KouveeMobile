package com.startdown.kouvee.repositories.sample;

import com.startdown.kouvee.api.sample.SampleService;
import com.startdown.kouvee.api.sample.SampleServiceProvider;

import retrofit2.Call;

public class PeopleRemoteDataSource implements PeopleDataSource {
    private SampleService service = SampleServiceProvider.getService();

    @Override
    public Call getPeople(int id) {
//        return service.getById(id);
        return  null;
    }

}
