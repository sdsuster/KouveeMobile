package com.startdown.kouvee.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.ViewGroup;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.service_cart.ServiceCartContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.presenters.ServiceCartPresenter;
import com.startdown.kouvee.utils.AddToCartDialogAlert;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.OnAddToCart;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.ServiceAdapter;
import com.startdown.kouvee.views.adapter.ServicePriceCartAdapter;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class AddServiceCartActivity extends AppCompatActivity implements ServiceCartContract.View,
        OnAdapterItemClickListener<ServicePriceCartAdapter.ViewHolder, ServicePrice> {

    public static final String ARG_ANIMALID = "ANIMALID";

    Long id;
    AlertDialog loadingDialog;

    ServiceCartContract.Presenter presenter;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    ServicePriceCartAdapter adapter;

    RecyclerViewSkeletonScreen skeleton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        id = getIntent().getLongExtra(ARG_ANIMALID, 0L);
        setContentView(R.layout.activity_add_service_cart);
        ButterKnife.bind(this);
        loadingDialog = ProgressDialogAlert.create(this);
        initRecyclerView();
        new ServiceCartPresenter(this);
    }


    private void initRecyclerView(){
        this.adapter = new ServicePriceCartAdapter(this);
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
    public void onServicePriceLoaded(BaseResponse<List<ServicePrice>> response) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                adapter.setServicePrices(response.getData());
            }
        }, 300);
    }

    @Override
    public void setPresenter(ServiceCartContract.Presenter presenter) {
        this.presenter = presenter;
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadServicePriceByAnimalId(id, "");
    }

    @Override
    public void onClick(ServicePriceCartAdapter.ViewHolder viewHolder, ServicePrice obj, int position) {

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
    public void onStoreUpdateReady(BaseResponse<ServiceCart> response) {
        loadingDialog.dismiss();

        final ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this
                .findViewById(android.R.id.content)).getChildAt(0);
        Snackbar.make(viewGroup, "Berhasil menambah ke keranjang", BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

}
