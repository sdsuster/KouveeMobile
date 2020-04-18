package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.animal.AnimalContract;
import com.startdown.kouvee.contracts.procurement.ProcurementContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.procurement.ProcurementRequest;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.presenters.AnimalPresenter;
import com.startdown.kouvee.presenters.ProcurementPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.AnimalSizeSpinnerAdapter;
import com.startdown.kouvee.views.adapter.AnimalTypeSpinnerAdapter;
import com.startdown.kouvee.views.adapter.SupplierSpinnerAdapter;
import com.startdown.kouvee.views.adapter.UserSpinnerAdapter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.val;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProcurementFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */

public class ProcurementFormFragment  extends Fragment implements  FormValidation, ProcurementContract.View, ParentActionHandler{
    private static final String ARG_PARAM1 = "object";

    @BindView(R.id.toolbar)
    MaterialToolbar materialToolbar;

    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    @BindView(R.id.filled_exposed_dropdown)
    AutoCompleteTextView supplierTL;

    boolean isEdit;
    boolean ready;

    // TODO: Rename and change types of parameters
    private Procurement object;
    Integer idSupplier;

    ProcurementPresenter presenter ;

    AlertDialog loadingDialog;

    ProcurementContract.View previewView;

    public ProcurementFormFragment() {
        // Required empty public constructor
    }
    public static ProcurementFormFragment newInstance(Procurement procurement, ProcurementContract.View view) {
        ProcurementFormFragment fragment = new ProcurementFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, procurement);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (Procurement) getArguments().getSerializable(ARG_PARAM1);
            isEdit = true;
        };

        new ProcurementPresenter(this);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);
        loadingDialog = ProgressDialogAlert.create(getActivity());
        initView();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_procurement_form, container, false);
    }

    private void initView(){
        AppCompatActivity activity  =((AppCompatActivity)getActivity());
        activity.setSupportActionBar(materialToolbar);
        // add back arrow to toolbar
        if (activity.getSupportActionBar() != null){
            activity.getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            activity.getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        materialToolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                getFragmentManager().popBackStack();
            }
        });



        saveBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                submit();
            }
        });

        supplierTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Supplier supplier = (Supplier) adapterView.getItemAtPosition(i);
                idSupplier = supplier.getId().intValue();
                supplierTL.setText(supplier.getName());
            }
        });

    }

    @Override
    public void reset() {
        supplierTL.setError("");
    }

    @Override
    public boolean validation() {
        reset();

        boolean valid = true;
        String name = supplierTL.getEditableText().toString();

        if(InputValidatorHelper.isNullOrEmpty(name)){
            supplierTL.setError("Tidak boleh kosong");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {

        if(validation()){
            hideKeyboard();
            loadingDialog.show();
            if(isEdit){
                presenter.update(this.object.getId(),
                        ProcurementRequest.builder().supplier(idSupplier).build());
            }else {
                presenter.store(ProcurementRequest.builder().supplier(idSupplier).build());

            }
        }
    }

    private void hideKeyboard(){
        View view = this.getActivity().getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override
    public void onStoreUpdateReady(BaseResponse<Procurement> response) {
        if(!isEdit){
            getFragmentManager().beginTransaction()
                    .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                    .replace(R.id.container, ProcurementPreviewFragment.newInstance(response.getData()))
                    .addToBackStack("parent")
                    .commit();

        }else {
            getFragmentManager().popBackStack();
            previewView.onStoreUpdateReady(response);
        }
        loadingDialog.dismiss();
    }

    @Override
    public void setPresenter(ProcurementPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onReadySupplier(final BaseResponse<List<Supplier>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                SupplierSpinnerAdapter adapter = new SupplierSpinnerAdapter(getContext(),
                        R.layout.dropdown_menu_popup_item,
                        data.getData());
                supplierTL.setAdapter(adapter);
                if( object!= null) {
                    supplierTL.setText(object.getSupplier().getName());
                    idSupplier = object.getSupplier().getId().intValue();
                }
            }
        }, ready?20:300);
    }

    @Override
    public void onError(String msg) {
        loadingDialog.dismiss();
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        presenter.loadDataSupplier();
    }
}

