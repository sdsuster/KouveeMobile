package com.startdown.kouvee.contracts.animal_type;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.presenters.AnimalTypePresenter;

import java.util.List;

public class AnimalTypeContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void store(AnimalTypeRequest animalType);
        void update(Long id, AnimalTypeRequest animalType);
        void delete(Long id);
        void search(String keyword);
    }
    public  interface View extends BaseView<AnimalTypePresenter>{
        default void onReady(BaseResponse<List<AnimalType>> list){};
        default void onStoreUpdateReady(BaseResponse<AnimalType> response){};
        default void onDeleteReady(BaseResponse<AnimalType> response){};
        void onError(String msg);
    }
}
