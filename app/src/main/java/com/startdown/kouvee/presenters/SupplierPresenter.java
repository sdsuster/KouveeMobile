package com.startdown.kouvee.presenters;

import com.startdown.kouvee.api.supplier.SupplierService;
import com.startdown.kouvee.api.supplier.SupplierServiceProvider;
import com.startdown.kouvee.contracts.supplier.SupplierContract;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.supplier.SupplierRequest;
import com.startdown.kouvee.models.base.BaseResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SupplierPresenter implements SupplierContract.Presenter{
    SupplierService supplierService = SupplierServiceProvider.getService();

    SupplierContract.View view;

    public SupplierPresenter(SupplierContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        supplierService.getAll().enqueue(new Callback<BaseResponse<List<Supplier>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Supplier>>> call, Response<BaseResponse<List<Supplier>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Supplier>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void store(SupplierRequest supplierData) {
        supplierService.store(supplierData).enqueue(new Callback<BaseResponse<Supplier>>() {
            @Override
            public void onResponse(Call<BaseResponse<Supplier>> call, Response<BaseResponse<Supplier>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat item baru.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Supplier>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void update(Long id, SupplierRequest supplierData) {
        supplierService.update(id, supplierData).enqueue(new Callback<BaseResponse<Supplier>>() {
            @Override
            public void onResponse(Call<BaseResponse<Supplier>> call, Response<BaseResponse<Supplier>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Supplier>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        supplierService.delete(id).enqueue(new Callback<BaseResponse<Supplier>>() {
            @Override
            public void onResponse(Call<BaseResponse<Supplier>> call, Response<BaseResponse<Supplier>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Supplier>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {

        supplierService.search(keyword).enqueue(new Callback<BaseResponse<List<Supplier>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Supplier>>> call, Response<BaseResponse<List<Supplier>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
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
