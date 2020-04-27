package com.startdown.kouvee.presenters;

import android.util.Log;

import com.startdown.kouvee.api.procurement.ProcurementService;
import com.startdown.kouvee.api.procurement.ProcurementServiceProvider;
import com.startdown.kouvee.api.product.ProductService;
import com.startdown.kouvee.api.product.ProductServiceProvider;
import com.startdown.kouvee.api.supplier.SupplierService;
import com.startdown.kouvee.api.supplier.SupplierServiceProvider;
import com.startdown.kouvee.contracts.procurement.ProcurementContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.procurement.DetailProcurementRequest;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.procurement.ProcurementRequest;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.supplier.Supplier;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class ProcurementPresenter implements ProcurementContract.Presenter {
    ProcurementService procurementService = ProcurementServiceProvider.getService();
    SupplierService supplierService = SupplierServiceProvider.getService();
    ProductService productService = ProductServiceProvider.getService();

    ProcurementContract.View view;

    public ProcurementPresenter(ProcurementContract.View view) {
        this.view = view;
        view.setPresenter(this);
    }

    @Override
    public void loadData() {
        procurementService.getAll().enqueue(new Callback<BaseResponse<List<Procurement>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Procurement>>> call, Response<BaseResponse<List<Procurement>>> response) {
                if (response.isSuccessful()){
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Procurement>>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void loadDataByID(Long id) {
        procurementService.getById(id).enqueue(new Callback<BaseResponse<Procurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<Procurement>> call, Response<BaseResponse<Procurement>> response) {
                if(response.isSuccessful()){
                    Log.d(TAG, "onResponse: "+response.body().getData());
                    view.onReadyByID(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Procurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void verify(Long id) {
        procurementService.verifyProcurement(id).enqueue(new Callback<BaseResponse<Procurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<Procurement>> call, Response<BaseResponse<Procurement>> response) {
                if(response.isSuccessful()){
                    Log.d(TAG, "onResponse: "+response.body().getStatus());
                    view.onVerifyReady(response.body());
                }else {
                    view.onError("Gagal mengkonfirmasi pesanan");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Procurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void confirm(Long id) {
        procurementService.confirmProcurement(id).enqueue(new Callback<BaseResponse<Procurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<Procurement>> call, Response<BaseResponse<Procurement>> response) {
                if(response.isSuccessful()){
                    view.onVerifyReady(response.body());
                }else {
                    view.onError("Gagal mengkonfirmasi pesanan");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Procurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void storeDetail(DetailProcurementRequest Procurement) {
        procurementService.storeDetail(Procurement).enqueue(new Callback<BaseResponse<DetailProcurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<DetailProcurement>> call, Response<BaseResponse<DetailProcurement>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateDetailReady(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<DetailProcurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void updateDetail(Long id,DetailProcurementRequest Procurement) {
        procurementService.updateDetail(id,Procurement).enqueue(new Callback<BaseResponse<DetailProcurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<DetailProcurement>> call, Response<BaseResponse<DetailProcurement>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateDetailReady(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<DetailProcurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void deleteDetail(Long id) {
        procurementService.deleteDetail(id).enqueue(new Callback<BaseResponse<DetailProcurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<DetailProcurement>> call, Response<BaseResponse<DetailProcurement>> response) {
                if(response.isSuccessful()){
                    view.onDeleteDetailReady(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<DetailProcurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }

    @Override
    public void store(ProcurementRequest Procurement) {
        procurementService.store(Procurement).enqueue(new Callback<BaseResponse<Procurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<Procurement>> call, Response<BaseResponse<Procurement>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal membuat data baru");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Procurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });
    }
    @Override
    public void update(Long id, ProcurementRequest Procurement) {
        procurementService.update(id, Procurement).enqueue(new Callback<BaseResponse<Procurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<Procurement>> call, Response<BaseResponse<Procurement>> response) {
                if(response.isSuccessful()){
                    view.onStoreUpdateReady(response.body());
                }else {
                    view.onError("Gagal mengubah item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Procurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());

            }
        });

    }

    @Override
    public void delete(Long id) {
        procurementService.delete(id).enqueue(new Callback<BaseResponse<Procurement>>() {
            @Override
            public void onResponse(Call<BaseResponse<Procurement>> call, Response<BaseResponse<Procurement>> response) {
                if(response.isSuccessful()){
                    view.onDeleteReady(response.body());
                }else {
                    view.onError("Gagal menghapus item.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<Procurement>> call, Throwable t) {
                view.onError(t.getLocalizedMessage());
            }
        });
    }

    @Override
    public void search(String keyword) {
        Log.d(TAG, "search: " + keyword);
        procurementService.search(keyword).enqueue(new Callback<BaseResponse<List<Procurement>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Procurement>>> call, Response<BaseResponse<List<Procurement>>> response) {
                if (response.isSuccessful()){
                    Log.d(TAG, "onResponse() returned: " + response.body().getData());
                    view.onReady(response.body());
                }else {
                    view.onError("Gagal menarik data.");
                }
            }

            @Override
            public void onFailure(Call<BaseResponse<List<Procurement>>> call, Throwable t) {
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
    public void loadDataProductBySupplier(Long id){
        productService.getProductBySupplier(id).enqueue(new Callback<BaseResponse<List<Product>>>() {
            @Override
            public void onResponse(Call<BaseResponse<List<Product>>> call, Response<BaseResponse<List<Product>>> response) {
                if (response.isSuccessful()){
                    view.onReadyBySupplier(response.body());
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
    public void start() {
        loadData();
    }
}
