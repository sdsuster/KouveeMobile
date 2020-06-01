package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.product.ProductService;
import com.startdown.kouvee.api.product.ProductServiceProvider;
import com.startdown.kouvee.api.service_price.ServicePriceService;
import com.startdown.kouvee.api.service_price.ServicePriceServiceProvider;
import com.startdown.kouvee.api.service_transaction.ServiceTransactionService;
import com.startdown.kouvee.api.service_transaction.ServiceTransactionServiceProvider;
import com.startdown.kouvee.contracts.home.HomeContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class HomePresenter implements HomeContract.Presenter {
    ProductService productService = ProductServiceProvider.getService();
    ServicePriceService servicePriceService = ServicePriceServiceProvider.getService();
    ServiceTransactionService serviceTransactionService = ServiceTransactionServiceProvider.getService();

    HomeContract.View view;

    public HomePresenter(HomeContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadDataProduct() {
        productService.getAll().enqueue(new Callback<BaseResponse<List<Product>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                if (response.isSuccessful()){
                    view.onReadyProduct(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Product>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void sortDataProduct(String sort) {
        String sortBy = "";
        String orderBy = "";
        if(sort.equalsIgnoreCase("harga tertinggi")){
            sortBy = "price";
            orderBy = "desc";
        }else if(sort.equalsIgnoreCase("harga terendah")){
            sortBy = "price";
            orderBy = "asc";
        }else if(sort.equalsIgnoreCase("stok terbanyak")){
            sortBy = "stock";
            orderBy = "desc";
        }else if(sort.equalsIgnoreCase("stok tersedikit")){
            sortBy = "stock";
            orderBy = "asc";
        }
        Log.d(TAG, "sortBy apa: "+sortBy);
        productService.getAllSorting(sortBy,orderBy).enqueue(new Callback<BaseResponse<List<Product>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                if (response.isSuccessful()){
                    Log.d(TAG, "onResponse: "+response.body().getData());
                    view.onReadyProduct(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Product>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void loadDataService() {
        servicePriceService.getAll().enqueue(new Callback<BaseResponse<List<ServicePrice>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServicePrice>>> call, Response<BaseResponse<List<ServicePrice>>> response) {
                if (response.isSuccessful()){
                    view.onReadyService(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<ServicePrice>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void loadDataServiceTransaction() {
        serviceTransactionService.getAll().enqueue(new Callback<BaseResponse<List<ServiceTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ServiceTransaction>>> call, Response<BaseResponse<List<ServiceTransaction>>> response) {
                if (response.isSuccessful()){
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
    public void start() {
        loadDataProduct();
        loadDataService();
        loadDataServiceTransaction();
    }
}
