package com.startdown.kouvee.views.fragments;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.ChangeTransform;
import android.transition.TransitionInflater;
import android.transition.TransitionSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.product_transaction.ProductTransactionContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;
import com.startdown.kouvee.presenters.ProductTransactionPresenter;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.ProductCartActivity;
import com.startdown.kouvee.views.adapter.ProductTransactionAdapter;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.NonNull;

public class ProductTransactionFragment extends Fragment implements ProductTransactionContract.View,
        SearchView.OnQueryTextListener, ParentActionHandler,
        OnAdapterItemClickListener<ProductTransactionAdapter.ViewHolder, ProductTransaction> {

    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.top_app_bar)
    AppBarLayout topAppBar;

    MaterialToolbar toolbar;

    SearchView searchView;

    ProductTransactionPresenter presenter;

    ProductTransactionAdapter productTransactionAdapter;

    RecyclerViewSkeletonScreen skeleton;

    MenuItem searchMenuItem;

    int actionMenuId;

    boolean ready;

    String query = "";

    ParentActionHandler fragmentParentAction;


    public ProductTransactionFragment() {
        // Required empty public constructor
    }

    public static ProductTransactionFragment newInstance() {

        return new ProductTransactionFragment();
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

        new ProductTransactionPresenter(this);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_master_product_transaction, container, false);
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


        SearchManager searchManager = (SearchManager)
                getActivity().getSystemService(Context.SEARCH_SERVICE);
        searchMenuItem = toolbar.getMenu().findItem(R.id.action_search);
        searchView = (SearchView) searchMenuItem.getActionView();

        searchView.setSearchableInfo(searchManager.
                getSearchableInfo(getActivity().getComponentName()));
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



    }

    private void initRecyclerView(){
        this.productTransactionAdapter = new ProductTransactionAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(productTransactionAdapter);
        skeleton();
    }


    private void skeleton(){

        skeleton = Skeleton.bind(recyclerView).adapter(productTransactionAdapter)
                .load(R.layout.product_transaction_card)
                .show();
    }

    @Override
    public void onReady(final BaseResponse<List<ProductTransaction>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                productTransactionAdapter.setServicePrices(data.getData());
            }
        }, ready?20:300);
    }


    @Override
    public void onError(String msg) {
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }


    @Override
    public void setPresenter(ProductTransactionPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onResume() {
        super.onResume();
        presenter.start();
    }

    @Override
    public boolean onQueryTextSubmit(String query) {
        presenter.search(query);
        return true;
    }
    @Override
    public boolean onQueryTextChange(String newText) {
        if (newText.equals("")){
            presenter.loadData();
        }
        query = newText;
        return true;
    }

    @Override
    public void onAdd() {
        Intent intent = new Intent(getActivity(), ProductCartActivity.class);
        startActivityForResult(intent, 1);
    }

    @Override
    public void onSearch() {
        searchMenuItem.expandActionView();
        topAppBar.setExpanded(true, true);
    }

    @Override
    public void onClick(ProductTransactionAdapter.ViewHolder obj, ProductTransaction productTransaction, int position) {
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        setExitTransition(TransitionInflater.from(getActivity()).inflateTransition(android.R.transition.fade));

        ProductTransactionPreviewFragment fragment = ProductTransactionPreviewFragment.newInstance(productTransaction);


        fragment.setAllowReturnTransitionOverlap(true);

//        transaction.addSharedElement(obj.priceTV, getString(R.string.service_price_name_transition));
        transaction.replace(R.id.container,  fragment);
        transaction.addToBackStack(getTag());
        transaction.commit();
        actionMenuId = fragment.customMenu();
        fragmentParentAction = fragment;
    }

    public class DetailsTransition extends TransitionSet {

        public DetailsTransition() {
            setOrdering(ORDERING_TOGETHER);
            addTransition(new ChangeBounds()).
                    addTransition(new ChangeTransform()).
                    addTransition(new ChangeImageTransform());
        }

    }


    @Override
    public int customMenu() {
        return actionMenuId;
    }

    @Override
    public void onMenuClick(MenuItem menuItem) {
        try {
            fragmentParentAction.onMenuClick(menuItem);
        }catch (Exception ignored){

        }
    }

    @Override
    public boolean isPopAll() {
        return fragmentParentAction.isPopAll();
    }
}
