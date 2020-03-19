package com.startdown.kouvee.views.fragments;

import android.app.SearchManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.presenters.AnimalSizePresenter;
import com.startdown.kouvee.presenters.ProductPresenter;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.adapter.AnimalSizeAdapter;
import com.startdown.kouvee.views.adapter.ProductAdapter;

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
import androidx.transition.Fade;
import androidx.transition.TransitionSet;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

import static androidx.constraintlayout.widget.Constraints.TAG;

public class MasterProductFragment extends Fragment implements ProductContract.View,
        SearchView.OnQueryTextListener, ParentActionHandler,
        OnAdapterItemClickListener<ProductAdapter.ViewHolder, Product> {

    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.top_app_bar)
    AppBarLayout topAppBar;

    MaterialToolbar toolbar;

    SearchView searchView;

    ProductPresenter presenter;

    ProductAdapter productAdapter;

    RecyclerViewSkeletonScreen skeleton;

    MenuItem searchMenuItem;

    int actionMenuId;

    boolean ready;

    String query = "";

    ParentActionHandler fragmentParentAction;


    public MasterProductFragment() {
        // Required empty public constructor
    }

    public static MasterProductFragment newInstance() {

        return new MasterProductFragment();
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

        new ProductPresenter(this);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_master_product, container, false);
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
        this.productAdapter = new ProductAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(productAdapter);
        skeleton();
    }


    private void skeleton(){

        skeleton = Skeleton.bind(recyclerView).adapter(productAdapter)
                .load(R.layout.product_card)
                .show();
    }

    @Override
    public void onReady(final BaseResponse<List<Product>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                productAdapter.setProducts(data.getData());
            }
        }, ready?20:300);
    }


    @Override
    public void onError(String msg) {
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void setPresenter(ProductPresenter presenter) {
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
//        FragmentManager fragmentManager= getFragmentManager();
//
//        setExitTransition(null);
//        FragmentTransaction fragTransaction = fragmentManager.beginTransaction();
//        fragTransaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_left,
//                R.anim.slide_out_right, R.anim.slide_in_right);
//        AnimalSizeFormFragment f = new AnimalSizeFormFragment();
//        fragTransaction.add(R.id.container, f);
//        fragTransaction.addToBackStack(getTag());
//        fragTransaction.commit();
//
//        fragmentParentAction = f;
//        actionMenuId = 0;
    }

    @Override
    public void onSearch() {
        searchMenuItem.expandActionView();
        topAppBar.setExpanded(true, true);
    }

    @Override
    public void onClick(ProductAdapter.ViewHolder obj, Product product, int position) {
//        FragmentManager fragmentManager = getFragmentManager();
//        FragmentTransaction transaction = fragmentManager.beginTransaction();
//
////        setExitTransition(TransitionInflater.from(getActivity()).inflateTransition(android.R.transition.fade));
//
//
//        AnimalSizePreviewFragment fragment = AnimalSizePreviewFragment.newInstance(animalSize);
//
//        fragment.setSharedElementEnterTransition(new MasterAnimalSizeFragment.DetailsTransition());
//        fragment.setEnterTransition(new Fade());
//        setExitTransition(new Fade());
//        fragment.setSharedElementReturnTransition(new MasterAnimalSizeFragment.DetailsTransition());
//
//        fragment.setAllowReturnTransitionOverlap(true);
//
//        transaction.addSharedElement(obj.nameTV, getString(R.string.animal_size_name_transition));
//        transaction.addSharedElement(obj.createdTV, getString(R.string.animal_size_created_transition));
//        transaction.replace(R.id.container,  fragment);
//        transaction.addToBackStack(getTag());
//        transaction.commit();
//        actionMenuId = fragment.customMenu();
//        fragmentParentAction = fragment;
    }

//    public class DetailsTransition extends TransitionSet {
//
//        public DetailsTransition() {
//            setOrdering(ORDERING_TOGETHER);
//            addTransition(new ChangeBounds()).
//                    addTransition(new ChangeTransform()).
//                    addTransition(new ChangeImageTransform());
//        }
//
//    }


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
