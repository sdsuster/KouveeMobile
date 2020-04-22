package com.startdown.kouvee.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.startdown.kouvee.api.AuthService.AuthService;
import com.startdown.kouvee.api.AuthService.AuthServiceProvider;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class Session {

    private static User user;

    private static SharedPreferences prefs;

    private static AuthService authService = AuthServiceProvider.getService();

    private static String token = "";

    private Session(){}

    public static void init(Context context){
        prefs = context.getSharedPreferences("session", Context.MODE_PRIVATE);
        token = prefs.getString("token", "");
    }

    public static void login(String username, String password, final Callback<BaseResponse<User>> callback){
        authService.login(UserRequest.builder().username(username).password(password).build())
                .enqueue(new Callback<BaseResponse<User>>() {
                    @Override
                    public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {
                        if (response.isSuccessful()){
                            fetchUser(response);
                            callback.onResponse(call, response);
                        }else{
                            callback.onResponse(call, response);
                        }
                    }

                    @Override
                    public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
                        callback.onFailure(call, t);
                    }
                });
    }

    public static void refresh(final Callback<BaseResponse<User>> callback){
        if(token != null){
            authService.refresh().enqueue(new Callback<BaseResponse<User>>() {
                @Override
                public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {
                    if(response.isSuccessful()){
                        fetchUser(response);
                        callback.onResponse(call, response);
                    }else {

                        user = null;
                        clearToken();
                    }
                }

                @Override
                public void onFailure(Call<BaseResponse<User>> call, Throwable t) {
                    callback.onFailure(call, t);
                }
            });
        }
    }

    private static void fetchUser(Response<BaseResponse<User>> res){
        String token = res.headers().get("Token");
        user = res.body().getData();
        setToken(token);
    }

    public static Boolean isSignedIn(){
        return !token.equals("");
    }

    public static String getToken(){
        return token;
    }

    private static void setToken(String token){
        Session.token = token;
        prefs.edit().putString("token", token).apply();
    }
    private static void clearToken(){
        prefs.edit().remove("token").apply();
    }
    public static User getUser() {
        return user;
    }
    public static void logout(){ clearToken(); }

}
