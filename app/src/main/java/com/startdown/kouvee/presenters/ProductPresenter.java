package com.startdown.kouvee.presenters;

import android.net.Uri;
import android.util.Log;

import com.startdown.kouvee.api.file.FileService;
import com.startdown.kouvee.api.file.FileServiceProvider;
import com.startdown.kouvee.api.product.ProductService;
import com.startdown.kouvee.api.product.ProductServiceProvider;
import com.startdown.kouvee.api.supplier.SupplierService;
import com.startdown.kouvee.api.supplier.SupplierServiceProvider;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.supplier.Supplier;

import java.io.File;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class ProductPresenter implements ProductContract.Presenter {
    ProductService productService = ProductServiceProvider.getService();
    SupplierService supplierService = SupplierServiceProvider.getService();
    FileService fileService = FileServiceProvider.getService();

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
    public void loadDataMinimum() {
        productService.getMinimum().enqueue(new Callback<BaseResponse<List<Product>>>() {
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
    public void store(ProductRequest Product, Uri img) {
        productService.store(Product).enqueue(new Callback<BaseResponse<Product>>() {
            @Override
            public void onResponse(Call<BaseResponse<Product>> call, Response<BaseResponse<Product>> response) {
                if(response.isSuccessful()){
                    File file = new File(img.getPath());
                    RequestBody reqFile = RequestBody.create(MediaType.parse("image/*"), file);
                    MultipartBody.Part body = MultipartBody.Part.createFormData("file", file.getName(), reqFile);
                    fileService.productImage(response.body().getData().getId(), body).enqueue(new Callback<BaseResponse<com.startdown.kouvee.models.product.Product>>() {
                        @Override
                        public void onResponse(Call<BaseResponse<com.startdown.kouvee.models.product.Product>> call, Response<BaseResponse<com.startdown.kouvee.models.product.Product>> response) {
                            if(response.isSuccessful()){view.onStoreUpdateReady(response.body());}else{
                                view.onError("Gagal mengupload gambar produk");}
                        }

                        @Override
                        public void onFailure(Call<BaseResponse<com.startdown.kouvee.models.product.Product>> call, Throwable t) {
                        }
                    });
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
    public void update(Long id, ProductRequest Product, Uri img) {
        productService.update(id, Product).enqueue(new Callback<BaseResponse<Product>>() {
            @Override
            public void onResponse(Call<BaseResponse<Product>> call, Response<BaseResponse<Product>> response) {
                if(response.isSuccessful()){

                    if(img == null){
                        view.onStoreUpdateReady(response.body());
                    }else{
                        File file = new File(img.getPath());
                        RequestBody reqFile = RequestBody.create(MediaType.parse("image/*"), file);
                        MultipartBody.Part body = MultipartBody.Part.createFormData("file", file.getName(), reqFile);
                        fileService.productImage(id, body).enqueue(new Callback<BaseResponse<com.startdown.kouvee.models.product.Product>>() {
                            @Override
                            public void onResponse(Call<BaseResponse<com.startdown.kouvee.models.product.Product>> call, Response<BaseResponse<com.startdown.kouvee.models.product.Product>> response) {
                                if(response.isSuccessful()){view.onStoreUpdateReady(response.body());}else{
                                    view.onError("Gagal mengupload gambar produk");}
                            }

                            @Override
                            public void onFailure(Call<BaseResponse<com.startdown.kouvee.models.product.Product>> call, Throwable t) {
                                view.onError("Gagal mengupload gambar produk");
                            }
                        });
                    }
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
        Log.d(TAG, "search: " + keyword);
        productService.search(keyword).enqueue(new Callback<BaseResponse<List<Product>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                if (response.isSuccessful()){
                    Log.d(TAG, "onResponse() returned: " + response.body().getData());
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
    public void loadDataSupplier(){
        supplierService.getAll().enqueue(new Callback<BaseResponse<List<Supplier>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Supplier>>> call, Response<BaseResponse<List<Supplier>>> response) {
                if (response.isSuccessful()){
                    view.onReadySupplier(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Supplier>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void start() {
        loadData();
    }
}
