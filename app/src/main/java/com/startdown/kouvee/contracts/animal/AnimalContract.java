package com.startdown.kouvee.contracts.animal;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.presenters.AnimalPresenter;

import java.util.List;

public class AnimalContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(AnimalRequest animal);
        void update(Long id, AnimalRequest animal);
        void delete(Long id);
        void search(String keyword);
    }
    public  interface View extends BaseView<AnimalPresenter>{
        default void onReady(BaseResponse<List<Animal>> list){};
        default void onStoreUpdateReady(BaseResponse<Animal> response){};
        default void onDeleteReady(BaseResponse<Animal> response){}
        void onError(String msg);
    }
}
