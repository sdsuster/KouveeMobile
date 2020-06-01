package com.startdown.kouvee.views.fragments;

import android.app.SearchManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.home.HomeContract;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.presenters.HomePresenter;
import com.startdown.kouvee.presenters.ProductPresenter;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.adapter.ProductAdapter;
import com.startdown.kouvee.views.adapter.ProductUserAdapter;
import com.startdown.kouvee.views.adapter.ServicePriceAdapter;
import com.startdown.kouvee.views.adapter.ServicePriceUserAdapter;
import com.startdown.kouvee.views.adapter.ServiceTransaction2Adapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.NonNull;

public class HomeFragment extends Fragment implements HomeContract.View, OnAdapterItemClickListener<ProductUserAdapter.ViewHolder, Product>{
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    @BindView(R.id.recyclerView2)
    RecyclerView recyclerView2;

    @BindView(R.id.recyclerView3)
    RecyclerView recyclerView3;

    @BindView(R.id.sort)
    Spinner sort;


    MaterialToolbar toolbar;

    HomePresenter presenter;

    ProductUserAdapter productAdapter;

    ServicePriceUserAdapter servicePriceUserAdapter;

    ServiceTransaction2Adapter serviceTransactionAdapter;

    RecyclerViewSkeletonScreen skeleton,skeleton2;

    MenuItem searchMenuItem;//////

    int actionMenuId;

    boolean ready;

    String query = "";

    ParentActionHandler fragmentParentAction;

    public HomeFragment() {
        // Required empty public constructor
    }

    public static HomeFragment newInstance() {

        return new HomeFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);

        new HomePresenter(this);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_home_user, container, false);
        ButterKnife.bind(this, view);
        ready = false;
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        initRecyclerView();
                        initView(view);
                        initSpinner();
                        ready = true;
                    }
                });
            }
        }, 300);
        // Inflate the layout for this fragment
        return view;
    }

    private void initView(View viewGroup){
        toolbar = viewGroup.findViewById(R.id.toolbar);
    }

    private void initRecyclerView(){
        this.productAdapter = new ProductUserAdapter(this);
        LinearLayoutManager horizontalLayoutManager
                = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(horizontalLayoutManager);
        recyclerView.setAdapter(productAdapter);
        skeleton();

        this.servicePriceUserAdapter = new ServicePriceUserAdapter();
        LinearLayoutManager horizontalLayoutManager2
                = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerView2.setLayoutManager(horizontalLayoutManager2);
        recyclerView2.setAdapter(servicePriceUserAdapter);
        skeleton2();

        this.serviceTransactionAdapter = new ServiceTransaction2Adapter();
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView3.setAdapter(serviceTransactionAdapter);

    }

    private void initSpinner(){
        List<String> list = new ArrayList<String>();
        list.add("harga tertinggi");
        list.add("harga terendah");
        list.add("stok terbanyak");
        list.add("stok tersedikit");
        ArrayAdapter<String> dataAdapter = new ArrayAdapter<String>(getContext(),
                android.R.layout.simple_spinner_item, list);
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sort.setAdapter(dataAdapter);


        sort.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                presenter.sortDataProduct(parent.getItemAtPosition(position).toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }

    private void skeleton(){
        skeleton = Skeleton.bind(recyclerView).adapter(productAdapter)
                .load(R.layout.product_user_card)
                .show();
    }

    private void skeleton2(){
        skeleton2 = Skeleton.bind(recyclerView).adapter(productAdapter)
                .load(R.layout.service_price_user_card)
                .show();
    }

    @Override
    public void onReadyProduct(final BaseResponse<List<Product>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                productAdapter.setProducts(data.getData());
            }
        }, ready?20:300);
    }

    @Override
    public void onReadyServiceTransaction(final BaseResponse<List<ServiceTransaction>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                serviceTransactionAdapter.setServicePrices(data.getData());
            }
        }, ready?20:300);
    }

    @Override
    public void onReadyService(final BaseResponse<List<ServicePrice>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                servicePriceUserAdapter.setServicePrices(data.getData());
            }
        }, ready?20:300);
    }


    @Override
    public void onError(String msg) {
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void setPresenter(HomePresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onClick(ProductUserAdapter.ViewHolder obj, Product product, int position) {
    }

    @Override
    public void onResume() {
        super.onResume();
        presenter.start();
    }
}
