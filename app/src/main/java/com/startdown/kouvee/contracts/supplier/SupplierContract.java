package com.startdown.kouvee.contracts.supplier;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.supplier.SupplierRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.presenters.SupplierPresenter;

import java.util.List;

public class SupplierContract {
    public interface Presenter extends BasePresenter{
         void loadData();
         void store(SupplierRequest supplierData);
         void update(Long id, SupplierRequest supplierData);
         void delete(Long id);
         void search(String keyword);
    }
    public  interface View extends BaseView<SupplierPresenter>{
        default void onReady(BaseResponse<List<Supplier>> list){};
        default void onStoreUpdateReady(BaseResponse<Supplier> response){};
        default void onDeleteReady(BaseResponse<Supplier> response){}
        void onError(String msg);
    }
}
