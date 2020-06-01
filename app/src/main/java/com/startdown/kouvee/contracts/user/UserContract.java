package com.startdown.kouvee.contracts.user;

import android.net.Uri;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.ChangePasswordRequest;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.presenters.UserPresenter;

import java.util.List;

public class UserContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void loadDataMe();
        void store(UserRequest user);
        void update(Long id, UserRequest user);
        void delete(Long id);
        void search(String keyword);
        void changePassword(ChangePasswordRequest request);
        void update(UserRequest user, Uri img);
    }
    public  interface View extends BaseView<UserPresenter>{
        default void onReady(BaseResponse<List<User>> list){};
        default void onStoreUpdateReady(BaseResponse<User> response){};
        default void onDeleteReady(BaseResponse<User> response){}
        default void onSuccess(String msg){}
        void onError(String msg);
    }
}
