package com.startdown.kouvee.views.fragments;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeClipBounds;
import androidx.transition.ChangeImageTransform;
import androidx.transition.ChangeTransform;
import androidx.transition.Explode;
import androidx.transition.Fade;
import androidx.transition.Slide;
import androidx.transition.Transition;
import androidx.transition.TransitionInflater;
import androidx.transition.TransitionSet;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.member.MemberContract;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.contracts.supplier.SupplierContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.presenters.MemberPresenter;
import com.startdown.kouvee.presenters.SupplierPresenter;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.UserActivity;
import com.startdown.kouvee.views.adapter.MemberAdapter;
import com.startdown.kouvee.views.adapter.SupplierAdapter;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class MasterMemberFragment extends Fragment implements MemberContract.View,
        SearchView.OnQueryTextListener, ParentActionHandler,
        OnAdapterItemClickListener<MemberAdapter.ViewHolder, User>{

    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;
    @BindView(R.id.top_app_bar)
    AppBarLayout topAppBar;

    MaterialToolbar toolbar;

    SearchView searchView;

    MemberPresenter presenter;

    MemberAdapter memberAdapter;

    RecyclerViewSkeletonScreen skeleton;

    MenuItem searchMenuItem;

    int actionMenuId;

    boolean ready;

    String query = "";

    ParentActionHandler fragmentParentAction;


    public MasterMemberFragment() {
        // Required empty public constructor
    }

    public static MasterMemberFragment newInstance() {

        return new MasterMemberFragment();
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

        new MemberPresenter(this);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_master_member, container, false);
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
        this.memberAdapter = new MemberAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(memberAdapter);
        skeleton();
    }


    private void skeleton(){

        skeleton = Skeleton.bind(recyclerView).adapter(memberAdapter)
                .load(R.layout.member_card)
                .show();

    }

    @Override
    public void onReady(final BaseResponse<List<User>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                memberAdapter.setMemberDatas(data.getData());
            }
        }, ready?20:300);
    }


    @Override
    public void onError(String msg) {
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void setPresenter(MemberPresenter presenter) {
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

//    @Override
//    public void onAdd() {
//        FragmentManager fragmentManager= getFragmentManager();
//
//        setExitTransition(null);
//        FragmentTransaction fragTransaction = fragmentManager.beginTransaction();
//        fragTransaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_left,
//                R.anim.slide_out_right, R.anim.slide_in_right);
//        MemberFormFragment f = new MemberFormFragment();
//        fragTransaction.add(R.id.container, f);
//        fragTransaction.addToBackStack(getTag());
//        fragTransaction.commit();
//
//        fragmentParentAction = f;
//        actionMenuId = 0;
//    }

    @Override
    public void onSearch() {
        searchMenuItem.expandActionView();
        topAppBar.setExpanded(true, true);
    }

    @Override
    public void onClick(MemberAdapter.ViewHolder obj, User memberData, int position) {
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

//        setExitTransition(TransitionInflater.from(getActivity()).inflateTransition(android.R.transition.fade));


        MemberPreviewFragment fragment = MemberPreviewFragment.newInstance(memberData);

        fragment.setSharedElementEnterTransition(new DetailsTransition());
        fragment.setEnterTransition(new Fade());
        setExitTransition(new Fade());
        fragment.setSharedElementReturnTransition(new DetailsTransition());

        fragment.setAllowReturnTransitionOverlap(true);

        transaction.addSharedElement(obj.nameTV, getString(R.string.member_name_transition));
        transaction.addSharedElement(obj.updatedByTV,getString(R.string.supplier_updated_transition));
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
