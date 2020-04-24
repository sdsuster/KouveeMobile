package com.startdown.kouvee.contracts.animal_user;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.presenters.AnimalUserPresenter;

import java.util.List;

public class AnimalUserContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(AnimalRequest animal);
        void update(Long id, AnimalRequest animal);
        void delete(Long id);
        void search(String keyword);
        void loadDataUser();
        void loadDataAnimalType();
        void loadDataAnimalSize();
    }
    public  interface View extends BaseView<AnimalUserPresenter>{
        default void onReady(BaseResponse<List<Animal>> list){};
        default void onStoreUpdateReady(BaseResponse<Animal> response){};
        default void onDeleteReady(BaseResponse<Animal> response){};
        default void onReadyAnimalType(BaseResponse<List<AnimalType>> list){};
        default void onReadyAnimalSize(BaseResponse<List<AnimalSize>> list){};
        default void onReadyUser(BaseResponse<List<User>> list){};
        void onError(String msg);
    }
}