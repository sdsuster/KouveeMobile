package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.product_transaction.ProductTransactionService;
import com.startdown.kouvee.api.product_transaction.ProductTransactionServiceProvider;
import com.startdown.kouvee.api.service_transaction.ServiceTransactionService;
import com.startdown.kouvee.api.service_transaction.ServiceTransactionServiceProvider;
import com.startdown.kouvee.contracts.history.HistoryContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class HistoryPresenter implements HistoryContract.Presenter {
    ServiceTransactionService serviceTransactionService = ServiceTransactionServiceProvider.getService();
    ProductTransactionService productTransactionService = ProductTransactionServiceProvider.getService();

    HistoryContract.View view;

    public HistoryPresenter(HistoryContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadDataServiceTransaction(String start, String end) {
        serviceTransactionService.getByDate(start,end).enqueue(new Callback<BaseResponse<List<ServiceTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServiceTransaction>>> call, Response<BaseResponse<List<ServiceTransaction>>> response) {
                if (response.isSuccessful()){
                    Log.d(TAG, "onResponse2: "+response.body().getData());
                    view.onReadyServiceTransaction(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServiceTransaction>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void loadDataServiceTransactionUser() {
        serviceTransactionService.getByUser().enqueue(new Callback<BaseResponse<List<ServiceTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServiceTransaction>>> call, Response<BaseResponse<List<ServiceTransaction>>> response) {
                if (response.isSuccessful()){
                    Log.d(TAG, "onResponse2: "+response.body().getData());
                    view.onReadyServiceTransaction(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServiceTransaction>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void loadDataProductTransaction(String start, String end)  {
        productTransactionService.getByDate(start,end).enqueue(new Callback<BaseResponse<List<ProductTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ProductTransaction>>> call, Response<BaseResponse<List<ProductTransaction>>> response) {
                if (response.isSuccessful()){
                    view.onReadyProductTransaction(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ProductTransaction>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void start() {
        loadDataServiceTransactionUser();
    }
}
