package com.startdown.kouvee.api.procurement;

import com.startdown.kouvee.api.animal.AnimalService;
import com.startdown.kouvee.api.base.BaseAPI;


public class ProcurementServiceProvider {
    private static ProcurementService instance = BaseAPI.getRetrofit().create(ProcurementService.class);
    private ProcurementServiceProvider(){}
    public static ProcurementService getService(){
        return instance;
    }
}