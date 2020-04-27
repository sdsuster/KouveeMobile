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
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.contracts.product_cart.ProductCartContract;
import com.startdown.kouvee.contracts.service_cart.ServiceCartContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ProductCart;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.presenters.ProductCartPresenter;
import com.startdown.kouvee.presenters.ServiceCartPresenter;
import com.startdown.kouvee.utils.AddToCartDialogAlert;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.OnAddToCart;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.ProductCartAdapter;
import com.startdown.kouvee.views.adapter.ServicePriceCartAdapter;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class AddProductCartActivity extends AppCompatActivity implements SearchView.OnQueryTextListener,
        ProductCartContract.View,
        OnAdapterItemClickListener<ProductCartAdapter.ViewHolder, Product> {

    public static final String ARG_ANIMALID = "ANIMALID";

    Long id;
    AlertDialog loadingDialog;

    ProductCartContract.Presenter presenter;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    String query = "";
    SearchView searchView;

    MenuItem searchMenuItem;

    MaterialToolbar toolbar;

    ProductCartAdapter adapter;

    RecyclerViewSkeletonScreen skeleton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product_cart);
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
        new ProductCartPresenter(this);
    }

    private void initRecyclerView(){
        this.adapter = new ProductCartAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
        skeleton();

    }

    private void skeleton(){

        skeleton = Skeleton.bind(recyclerView).adapter(adapter)
                .load(R.layout.product_cart_card)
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
    public void onProductLoaded(BaseResponse<List<Product>> response) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                adapter.setServicePrices(response.getData());
            }
        }, 300);
    }

    @Override
    public void setPresenter(ProductCartContract.Presenter presenter) {
        this.presenter = presenter;
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadProduct(query);
    }

    @Override
    public void onClick(ProductCartAdapter.ViewHolder viewHolder, Product obj, int position) {

        AlertDialog addToCartDialog = AddToCartDialogAlert.create(this, new OnAddToCart() {
            @Override
            public void onAdd(int total) {
                loadingDialog.show();
                presenter.store(obj.getId(), total);
            }
        }, 999999999, 1);
        addToCartDialog.show();
    }

    @Override
    public void onStoreUpdateReady(BaseResponse<ProductCart> response) {
        loadingDialog.dismiss();

        final ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this
                .findViewById(android.R.id.content)).getChildAt(0);
        Snackbar.make(viewGroup, "Berhasil menambah ke keranjang", BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public boolean onQueryTextSubmit(String query) {
        skeleton();
        presenter.loadProduct(query);
        this.query = query;
        return true;
    }
    @Override
    public boolean onQueryTextChange(String newText) {
        if (newText.equals("")){
            presenter.loadProduct("");
        }
        return true;
    }
}
