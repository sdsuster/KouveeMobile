package com.startdown.kouvee.contracts.history;

import com.startdown.kouvee.contracts.base.BasePresenter;
import com.startdown.kouvee.contracts.base.BaseView;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.presenters.HistoryPresenter;

import java.util.List;

public class HistoryContract {
    public interface Presenter extends BasePresenter {
        void loadDataServiceTransaction(String start, String end);
        void loadDataServiceTransactionUser();
        void loadDataProductTransaction(String start, String end);
    }
    public  interface View extends BaseView<HistoryPresenter> {
        default void onReadyProductTransaction(BaseResponse<List<ProductTransaction>> list){};
        default void onReadyServiceTransaction(BaseResponse<List<ServiceTransaction>> list){};
        void onError(String msg);
    }
}
