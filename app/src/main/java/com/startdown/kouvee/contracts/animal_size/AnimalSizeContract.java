package com.startdown.kouvee.contracts.animal_size;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.presenters.AnimalSizePresenter;

import java.util.List;

public class AnimalSizeContract {
    public interface Presenter extends BasePresenter{
         void loadData();
         void store(AnimalSizeRequest animalSize);
         void update(Long id, AnimalSizeRequest animalSize);
         void delete(Long id);
         void search(String keyword);
    }
    public  interface View extends BaseView<AnimalSizePresenter>{
        default void onReady(BaseResponse<List<AnimalSize>> list){};
        default void onStoreUpdateReady(BaseResponse<AnimalSize> response){};
        default void onDeleteReady(BaseResponse<AnimalSize> response){}
        void onError(String msg);
    }
}
