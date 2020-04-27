package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.cart.ProductCartService;
import com.startdown.kouvee.api.cart.ProductCartServiceProvider;
import com.startdown.kouvee.api.product.ProductService;
import com.startdown.kouvee.api.product.ProductServiceProvider;
import com.startdown.kouvee.contracts.product_cart.ProductCartContract;
import com.startdown.kouvee.contracts.service_cart.ServiceCartContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ProductCart;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;
import com.startdown.kouvee.models.service_price.ServicePrice;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class ProductCartPresenter implements ProductCartContract.Presenter {
    ProductCartService productCartService = ProductCartServiceProvider.getService();
    ProductService productService = ProductServiceProvider.getService();

    ProductCartContract.View view;

    public ProductCartPresenter(ProductCartContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        productCartService.get().enqueue(new Callback<BaseResponse<ProductCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ProductCart>> call, Response<BaseResponse<ProductCart>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ProductCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void loadProduct(String keyword) {
        if(keyword!=""){
            productService.search(keyword).enqueue(new Callback<BaseResponse<List<Product>>>() {
                @Override
                public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                    if(response.isSuccessful()){
                        view.onProductLoaded(response.body());
                    }else {
                        view.onError("Gagal menarik data harga layanan.");
                    }
                }

                @Override
                public void onFailure(Call<BaseResponse<List<Product>>> call, Throwable t) {
                    view.onError(t.getLocalizedMessage());
                }
            });
        }else{
            productService.getAll().enqueue(new Callback<BaseResponse<List<Product>>>() {
                @Override
                public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                    if(response.isSuccessful()){
                        view.onProductLoaded(response.body());
                    }else {
                        view.onError("Gagal menarik data harga layanan.");
                    }
                }

                @Override
                public void onFailure(Call<BaseResponse<List<Product>>> call, Throwable t) {
                    view.onError(t.getLocalizedMessage());
                }
            });
        }
    }

    @Override
    public void store(Long id, int total) {
        Log.d(TAG, "store: "+total);
        productCartService.store(id, total).enqueue(new Callback<BaseResponse<ProductCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ProductCart>> call, Response<BaseResponse<ProductCart>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat item baru.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ProductCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, int total) {
        productCartService.update(id, total).enqueue(new Callback<BaseResponse<ProductCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ProductCart>> call, Response<BaseResponse<ProductCart>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ProductCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        productCartService.delete(id).enqueue(new Callback<BaseResponse<ProductCart>>() {
            @Override
            public void onResponse(Call<BaseResponse<ProductCart>> call, Response<BaseResponse<ProductCart>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ProductCart>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

//        serviceCartService.search(keyword).enqueue(new Callback<BaseResponse<List<AnimalType>>>() {
//            @Override
//            public void onResponse(Call<BaseResponse<List<AnimalType>>> call, Response<BaseResponse<List<AnimalType>>> response) {
//                if (response.isSuccessful()){
//                    view.onReady(response.body());
//                }else {
//                    view.onError("Gagal menarik data.");
//                }
//            }
//
//            @Override
//            public void onFailure(Call<BaseResponse<List<AnimalType>>> call, Throwable t) {
//                view.onError(t.getLocalizedMessage());
//
//            }
//        });
    }

    @Override
    public void checkout() {
        productCartService.checkout().enqueue(new Callback<BaseResponse<ProductTransaction>>() {
            @Override
            public void onResponse(Call<BaseResponse<ProductTransaction>> call, Response<BaseResponse<ProductTransaction>> response) {
                if(response.isSuccessful()){
                    view.onCheckoutSuccess();
                }else {
                    view.onError("Gagal melakukan checkout.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<ProductTransaction>> call, Throwable t) {
                view.onError(t.getMessage());
            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}
