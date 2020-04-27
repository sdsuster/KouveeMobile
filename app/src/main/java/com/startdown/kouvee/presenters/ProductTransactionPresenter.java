package com.startdown.kouvee.presenters;

        import com.startdown.kouvee.api.cart.ProductCartService;
        import com.startdown.kouvee.api.cart.ProductCartServiceProvider;
        import com.startdown.kouvee.api.product_transaction.ProductTransactionService;
        import com.startdown.kouvee.api.product_transaction.ProductTransactionServiceProvider;
        import com.startdown.kouvee.contracts.product_transaction.ProductTransactionContract;
        import com.startdown.kouvee.models.base.BaseResponse;
        import com.startdown.kouvee.models.product.Product;
        import com.startdown.kouvee.models.product.ProductRequest;
        import com.startdown.kouvee.models.product_transaction.ProductTransaction;
        import com.startdown.kouvee.models.service.Service;
        import com.startdown.kouvee.models.service.ServiceRequest;
        import com.startdown.kouvee.models.service_transaction.ServiceTransaction;

        import java.util.List;

        import retrofit2.Call;
        import retrofit2.Callback;
        import retrofit2.Response;

public class ProductTransactionPresenter implements ProductTransactionContract.Presenter{
    ProductTransactionService productTransactionService = ProductTransactionServiceProvider.getService();
    //    AnimalService animalService = AnimalServiceProvider.getService();
    ProductCartService productCartService = ProductCartServiceProvider.getService();

    ProductTransactionContract.View view;

    public ProductTransactionPresenter(ProductTransactionContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        productTransactionService.getAll().enqueue(new Callback<BaseResponse<List<ProductTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ProductTransaction>>> call, Response<BaseResponse<List<ProductTransaction>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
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
    public void store(ProductRequest service) {
        productTransactionService.store(service).enqueue(new Callback<BaseResponse<Product>>() {
            @Override
            public void onResponse(Call<BaseResponse<Product>> call, Response<BaseResponse<Product>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat item baru.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Product>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, ProductRequest service) {
        productTransactionService.update(id, service).enqueue(new Callback<BaseResponse<Product>>() {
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
        productTransactionService.delete(id).enqueue(new Callback<BaseResponse<Product>>() {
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
        productTransactionService.search(keyword).enqueue(new Callback<BaseResponse<List<ProductTransaction>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<ProductTransaction>>> call, Response<BaseResponse<List<ProductTransaction>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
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
        loadData();
    }
}
