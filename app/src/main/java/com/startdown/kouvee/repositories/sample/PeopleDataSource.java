package com.startdown.kouvee.repositories.sample;

import com.startdown.kouvee.models.people.People;

import retrofit2.Call;

public interface PeopleDataSource {
    Call getPeople(int id);

}
