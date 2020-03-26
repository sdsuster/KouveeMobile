package com.startdown.kouvee.api.member;


import com.startdown.kouvee.api.base.BaseAPI;


public class MemberServiceProvider {
    private static MemberService instance = BaseAPI.getRetrofit().create(MemberService.class);
    private MemberServiceProvider(){}
    public static MemberService getService(){
        return instance;
    }
}
