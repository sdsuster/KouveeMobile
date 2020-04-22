package com.startdown.kouvee.contracts.member;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service.ServiceRequest;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.presenters.AnimalSizePresenter;
import com.startdown.kouvee.presenters.MemberPresenter;
import com.startdown.kouvee.presenters.ServicePresenter;

import java.util.List;
public class MemberContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(UserRequest user);
        void update(Long id, UserRequest user);
        void delete(Long id);
        void search(String keyword);
        void changeRole(Long id, String role);
    }
    public  interface View extends BaseView<MemberPresenter>{
        default void onReady(BaseResponse<List<User>> list){};
        default void onStoreUpdateReady(BaseResponse<User> response){};
        default void onDeleteReady(BaseResponse<User> response){}
        void onError(String msg);
    }
}
