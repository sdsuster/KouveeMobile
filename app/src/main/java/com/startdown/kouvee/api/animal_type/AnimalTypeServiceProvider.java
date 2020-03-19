package com.startdown.kouvee.api.animal_type;

import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.api.base.BaseAPI;
import com.startdown.kouvee.models.animal_type.AnimalType;

public class AnimalTypeServiceProvider {
    private static AnimalTypeService instance = BaseAPI.getRetrofit().create(AnimalTypeService.class);
    private AnimalTypeServiceProvider(){}
    public static AnimalTypeService getService(){
        return instance;
    }
}

