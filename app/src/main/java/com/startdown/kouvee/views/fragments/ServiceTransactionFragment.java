package com.startdown.kouvee.views.fragments;

import android.app.SearchManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.TransitionInflater;
import androidx.transition.TransitionSet;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.service_price.ServicePriceContract;
import com.startdown.kouvee.contracts.service_transaction.ServiceTransactionContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.presenters.ServicePricePresenter;
import com.startdown.kouvee.presenters.ServiceTransactionPresenter;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.adapter.ServicePriceAdapter;
import com.startdown.kouvee.views.adapter.ServiceTransactionAdapter;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ServiceTransactionFragment extends Fragment implements ServiceTransactionContract.View,
        SearchView.OnQueryTextListener, ParentActionHandler,
        OnAdapterItemClickListener<ServiceTransactionAdapter.ViewHolder, ServiceTransaction> {

    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.top_app_bar)
    AppBarLayout topAppBar;

    MaterialToolbar toolbar;

    SearchView searchView;

    ServiceTransactionPresenter presenter;

    ServiceTransactionAdapter serviceTransactionAdapter;

    RecyclerViewSkeletonScreen skeleton;

    MenuItem searchMenuItem;

    int actionMenuId;

    boolean ready;

    String query = "";

    ParentActionHandler fragmentParentAction;


    public ServiceTransactionFragment() {
        // Required empty public constructor
    }

    public static ServiceTransactionFragment newInstance() {

        return new ServiceTransactionFragment();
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

        new ServiceTransactionPresenter(this);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_master_service_transaction, container, false);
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
        this.serviceTransactionAdapter = new ServiceTransactionAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(serviceTransactionAdapter);
        skeleton();
    }


    private void skeleton(){

        skeleton = Skeleton.bind(recyclerView).adapter(serviceTransactionAdapter)
                .load(R.layout.service_prize_card)
                .show();
    }

    @Override
    public void onReady(final BaseResponse<List<ServiceTransaction>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                serviceTransactionAdapter.setServicePrices(data.getData());
            }
        }, ready?20:300);
    }


    @Override
    public void onError(String msg) {
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void setPresenter(ServiceTransactionPresenter presenter) {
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
        FragmentManager fragmentManager= getFragmentManager();

        setExitTransition(null);
        FragmentTransaction fragTransaction = fragmentManager.beginTransaction();
        fragTransaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_left,
                R.anim.slide_out_right, R.anim.slide_in_right);
        ServiceTransactionFormFragment f = new ServiceTransactionFormFragment();
        fragTransaction.add(R.id.container, f);
        fragTransaction.addToBackStack(getTag());
        fragTransaction.commit();

        fragmentParentAction = f;
        actionMenuId = 0;
    }

    @Override
    public void onSearch() {
        searchMenuItem.expandActionView();
        topAppBar.setExpanded(true, true);
    }

    @Override
    public void onClick(ServiceTransactionAdapter.ViewHolder obj, ServiceTransaction serviceTransaction, int position) {
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        setExitTransition(TransitionInflater.from(getActivity()).inflateTransition(android.R.transition.fade));

        ServiceTransactionPreviewFragment fragment = ServiceTransactionPreviewFragment.newInstance(serviceTransaction);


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


