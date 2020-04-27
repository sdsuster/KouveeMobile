package com.startdown.kouvee.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.app.SearchManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.procurement.ProcurementContract;
import com.startdown.kouvee.contracts.service_cart.ServiceCartContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.procurement.DetailProcurementRequest;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.presenters.ProcurementPresenter;
import com.startdown.kouvee.utils.AddToCartDialogAlert;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.OnAddToCart;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.ProductSupplierCartAdapter;
import com.startdown.kouvee.views.adapter.ServicePriceCartAdapter;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class AddProcurementCartActivity extends AppCompatActivity implements SearchView.OnQueryTextListener,
        ProcurementContract.View,
        OnAdapterItemClickListener<ProductSupplierCartAdapter.ViewHolder, Product> {

    public static final String ARG_SUPPLIERID = "SUPPLIERID";
    public static final String ARG_PROCUREMENTID = "PROCUREMENTID";

    Long id,idProcurement;
    AlertDialog loadingDialog;

    ProcurementContract.Presenter presenter;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    String query = "";
    androidx.appcompat.widget.SearchView searchView;

    MenuItem searchMenuItem;

    MaterialToolbar toolbar;

    ProductSupplierCartAdapter adapter;

    RecyclerViewSkeletonScreen skeleton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        id = getIntent().getLongExtra(ARG_SUPPLIERID, 0);
        idProcurement = getIntent().getLongExtra(ARG_PROCUREMENTID, 0);
        setContentView(R.layout.activity_add_procurement_cart);
        ButterKnife.bind(this);
        loadingDialog = ProgressDialogAlert.create(this);
        toolbar = findViewById(R.id.toolbar);



        SearchManager searchManager = (SearchManager)
                this.getSystemService(Context.SEARCH_SERVICE);
        searchMenuItem = toolbar.getMenu().findItem(R.id.action_search);
        searchView = (SearchView) searchMenuItem.getActionView();

        searchView.setSearchableInfo(searchManager.
                getSearchableInfo(this.getComponentName()));
        searchView.setSubmitButtonEnabled(true);
        searchView.setOnQueryTextListener(this);
        searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if(!b) {
                    searchMenuItem.collapseActionView();
                    searchView.setQuery("", false);
                }
            }
        });
        initRecyclerView();
        new ProcurementPresenter(this);
    }

    private void initRecyclerView(){
        this.adapter = new ProductSupplierCartAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        skeleton();

    }

    private void skeleton(){

        skeleton = Skeleton.bind(recyclerView).adapter(adapter)
                .load(R.layout.animal_size_card)
                .show();

    }
    @Override
    public void onError(String msg) {

        loadingDialog.dismiss();
        final ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this
                .findViewById(android.R.id.content)).getChildAt(0);
        Snackbar.make(viewGroup, msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void onReadyBySupplier(BaseResponse<List<Product>> response) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                adapter.setServicePrices(response.getData());
            }
        }, 300);
    }

    @Override
    public void setPresenter(ProcurementPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadDataProductBySupplier(id);
    }

    @Override
    public void onClick(ProductSupplierCartAdapter.ViewHolder viewHolder, Product obj, int position) {
        AlertDialog addToCartDialog = AddToCartDialogAlert.create(this, new OnAddToCart() {
            @Override
            public void onAdd(int total) {
                loadingDialog.show();
                presenter.storeDetail(DetailProcurementRequest.builder().procurement(idProcurement).product(obj.getId()).totalItem(String.valueOf(total)).build());
            }
        }, 999999999, 1);
        addToCartDialog.show();
    }

    @Override
    public void onStoreUpdateDetailReady(BaseResponse<DetailProcurement> response) {
        loadingDialog.dismiss();

        final ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this
                .findViewById(android.R.id.content)).getChildAt(0);
        Snackbar.make(viewGroup, "Berhasil menambah ke keranjang", BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public boolean onQueryTextSubmit(String query) {
//        skeleton();
//        presenter.loadServicePriceByAnimalId(id, query);
//        this.query = query;
        return true;
    }
    @Override
    public boolean onQueryTextChange(String newText) {
//        if (newText.equals("")){
//            presenter.loadServicePriceByAnimalId(id, "");
//        }
        return true;
    }
}
