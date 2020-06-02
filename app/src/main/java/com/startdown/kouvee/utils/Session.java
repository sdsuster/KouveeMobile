package com.startdown.kouvee.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessaging;
import com.startdown.kouvee.api.AuthService.AuthService;
import com.startdown.kouvee.api.AuthService.AuthServiceProvider;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;

import java.io.IOException;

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
                            FirebaseInstanceId.getInstance().getInstanceId()
                                    .addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                                        @Override
                                        public void onComplete(@NonNull Task<InstanceIdResult> task) {
                                            if(task.isSuccessful()){
                                                String token = task.getResult().getToken();
                                                authService.sendToken(token).enqueue(new Callback<BaseResponse<User>>() {
                                                    @Override
                                                    public void onResponse(Call<BaseResponse<User>> call, Response<BaseResponse<User>> response) {

                                                    }

                                                    @Override
                                                    public void onFailure(Call<BaseResponse<User>> call, Throwable t) {

                                                    }
                                                });
                                            }else {
                                                if(task.getException() != null){
                                                    task.getException().printStackTrace();
                                                }
                                            }
                                        }
                                    });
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
    public static void logout(){

        try {
            FirebaseInstanceId.getInstance().deleteInstanceId();

        } catch (IOException e) {
            e.printStackTrace();
        }
        clearToken();
    }

}
