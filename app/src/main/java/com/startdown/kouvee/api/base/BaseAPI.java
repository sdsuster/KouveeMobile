package com.startdown.kouvee.api.base;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.startdown.kouvee.utils.Configuration;
import com.startdown.kouvee.utils.Session;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Date;

import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class BaseAPI {
    private static Retrofit instance;
    private BaseAPI(){
    }
    public static  Retrofit getRetrofit(){
        if(instance == null){
            instance = buildInstance();
        }
        return instance;
    }
    private static Retrofit buildInstance(){
        OkHttpClient.Builder clientBuilder = new OkHttpClient.Builder();

        Interceptor headerAuthorizationInterceptor = new Interceptor() {
            @Override
            public okhttp3.Response intercept(Chain chain) throws IOException {
                okhttp3.Request request = chain.request();
                if(!Session.getToken().equals("")){
                    Headers headers = request.headers().newBuilder().add("Authorization", Session.getToken()).build();
                    request = request.newBuilder().headers(headers).build();
                }
                return chain.proceed(request);
            }
        };

        clientBuilder.addInterceptor(headerAuthorizationInterceptor);
        GsonBuilder builder = new GsonBuilder();

        builder.registerTypeAdapter(Date.class, new JsonDeserializer<Date>() {
            public Date deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                return new Date(json.getAsJsonPrimitive().getAsLong());
            }
        });

        return new Retrofit.Builder()
                .baseUrl(Configuration.BaseAPI)
                .client(clientBuilder.build())
                .addConverterFactory(GsonConverterFactory.create(builder.create()))
                .build();
    }
}
