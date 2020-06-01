package com.startdown.kouvee.views.fragments;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.history.HistoryContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.presenters.HistoryPresenter;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.views.adapter.ServiceTransaction2Adapter;
import com.startdown.kouvee.views.adapter.ServiceTransactionAdapter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.NonNull;
import lombok.val;

public class ServiceUserFragment extends Fragment implements HistoryContract.View, OnAdapterItemClickListener<ServiceTransactionAdapter.ViewHolder, ServiceTransaction> {

    @BindView(R.id.recyclerView2)
    RecyclerView recyclerView2;

    @BindView(R.id.startDate)
    TextInputEditText startDate;
    @BindView(R.id.endDate)
    TextInputEditText endDate;


    @BindView(R.id.searchBTN)
    MaterialButton searchBTN;

    MaterialToolbar toolbar;

    HistoryPresenter presenter;

    ServiceTransactionAdapter serviceTransactionAdapter;

    RecyclerViewSkeletonScreen skeleton,skeleton2;

    MenuItem searchMenuItem;//////

    Date start,end;

    int actionMenuId;

    boolean ready;

    String query = "";

    ParentActionHandler fragmentParentAction;

    public ServiceUserFragment() {
        // Required empty public constructor
    }

    public static ServiceUserFragment newInstance() {

        return new ServiceUserFragment();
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

        new HistoryPresenter(this);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        final View view = inflater.inflate(R.layout.fragment_service_user, container, false);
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
        startDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("BirthDate", "IN HERE");
                val builder = MaterialDatePicker.Builder.datePicker();
                val picker = builder.build();
                picker.show(getFragmentManager(), picker.toString());

                picker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override public void onPositiveButtonClick(Long selection) {
                        startDate.setText(picker.getHeaderText());
                        start = new Date(selection * 1000);
                        Log.d("ivana", startDate.toString());
                    }
                });
            }
        });

        endDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("BirthDate", "IN HERE");
                val builder = MaterialDatePicker.Builder.datePicker();
                val picker = builder.build();
                picker.show(getFragmentManager(), picker.toString());

                picker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override public void onPositiveButtonClick(Long selection) {
                        endDate.setText(picker.getHeaderText());
                        end = new Date(selection * 1000);
                        Log.d("ivana", startDate.toString());
                    }
                });
            }
        });

        searchBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                search();
            }
        });
//        SearchManager searchManager = (SearchManager)
//                getActivity().getSystemService(Context.SEARCH_SERVICE);
//        searchMenuItem = toolbar.getMenu().findItem(R.id.action_search);
//        searchView = (SearchView) searchMenuItem.getActionView();
//
//        searchView.setSearchableInfo(searchManager.
//                getSearchableInfo(getActivity().getComponentName()));
//        searchView.setSubmitButtonEnabled(true);
//        searchView.setOnQueryTextListener(this);
//        searchView.setOnQueryTextFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View view, boolean b) {
//                if(!b) {
//                    searchMenuItem.collapseActionView();
//                    searchView.setQuery("", false);
//                }
//            }
//        });

    }

    private void initRecyclerView(){
        this.serviceTransactionAdapter = new ServiceTransactionAdapter(this);
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView2.setAdapter(serviceTransactionAdapter);
        skeleton2();
    }

    private void skeleton2(){
        skeleton2 = Skeleton.bind(recyclerView2).adapter(serviceTransactionAdapter)
                .load(R.layout.service_transaction_card)
                .show();
    }

    public void search() {
        String date1 = "",date2 = "";
        String start = startDate.getText().toString();
        String end = endDate.getText().toString();
        try {
            Date startDate =new SimpleDateFormat("dd MMM yyyy").parse(start);
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            date1 = formatter.format(startDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        try {
            Date endDate =new SimpleDateFormat("dd MMM yyyy").parse(end);
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            date2 = formatter.format(endDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        skeleton2();
        presenter.loadDataServiceTransaction(date1,date2);
//        if(validation()){
//            hideKeyboard();
//            loadingDialog.show();
//            if(isEdit){
//                presenter.update(this.object.getId(),
//                        UserRequest.builder().name(name).address(address).telephone(telephone).birthDate(date).build());
//
//            }else{
//                presenter.store (UserRequest.builder().name(name).address(address).telephone(telephone).birthDate(date).build());
//            }
//        }
    }

    @Override
    public void onReadyServiceTransaction(final BaseResponse<List<ServiceTransaction>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton2.hide();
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
    public void setPresenter(HistoryPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onClick(ServiceTransactionAdapter.ViewHolder obj, ServiceTransaction productTransaction, int position) {
    }

    @Override
    public void onResume() {
        super.onResume();
        presenter.start();
    }
}
