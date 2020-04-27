package com.startdown.kouvee.contracts.procurement;

import android.net.Uri;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.procurement.DetailProcurementRequest;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.procurement.ProcurementRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.presenters.ProcurementPresenter;

import java.util.List;

public class ProcurementContract {
    public interface Presenter extends BasePresenter{
        void loadData();
        void loadDataByID(Long id);
        void verify(Long id);
        void confirm(Long id);
        void store(ProcurementRequest procurement);
        void storeDetail(DetailProcurementRequest detailProcurement);
        void updateDetail(Long id,DetailProcurementRequest detailProcurement);
        void deleteDetail(Long id);
        void update(Long id, ProcurementRequest procurement);
        void delete(Long id);
        void search(String keyword);
        void loadDataProductBySupplier(Long id);
        void loadDataSupplier();
    }
    public  interface View extends BaseView<ProcurementPresenter>{
        default void onReady(BaseResponse<List<Procurement>> list){};
        default void onReadyByID(BaseResponse<Procurement> response){};
        default void onReadyBySupplier(BaseResponse<List<Product>> response){};
        default void onVerifyReady(BaseResponse<Procurement> response){};
        default void onStoreUpdateReady(BaseResponse<Procurement> response){};
        default void onStoreUpdateDetailReady(BaseResponse<DetailProcurement> response){};
        default void onDeleteReady(BaseResponse<Procurement> response){};
        default void onDeleteDetailReady(BaseResponse<DetailProcurement> response){};
        default void onReadySupplier(BaseResponse<List<Supplier>>list){};
        void onError(String msg);
    }
}
