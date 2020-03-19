package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.product.ProductService;
import com.startdown.kouvee.api.product.ProductServiceProvider;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductPresenter implements ProductContract.Presenter {
    ProductService productService = ProductServiceProvider.getService();

    ProductContract.View view;

    public ProductPresenter(ProductContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        productService.getAll().enqueue(new Callback<BaseResponse<List<Product>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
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
    public void store(ProductRequest Product) {
        productService.store(Product).enqueue(new Callback<BaseResponse<Product>>() {
            @Override
            public void onResponse(Call<BaseResponse<Product>> call, Response<BaseResponse<Product>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat product baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Product>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, ProductRequest Product) {
        productService.update(id, Product).enqueue(new Callback<BaseResponse<Product>>() {
            @Override
            public void onResponse(Call<BaseResponse<Product>> call, Response<BaseResponse<Product>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Product>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        productService.delete(id).enqueue(new Callback<BaseResponse<Product>>() {
            @Override
            public void onResponse(Call<BaseResponse<Product>> call, Response<BaseResponse<Product>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Product>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

        productService.search(keyword).enqueue(new Callback<BaseResponse<List<Product>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Product>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}
