package com.startdown.kouvee.api.file;

import com.startdown.kouvee.api.animal.AnimalService;
import com.startdown.kouvee.api.base.BaseAPI;


public class FileServiceProvider {
    private static FileService instance = BaseAPI.getRetrofit().create(FileService.class);
    private FileServiceProvider(){}
    public static FileService getService(){
        return instance;
    }
}