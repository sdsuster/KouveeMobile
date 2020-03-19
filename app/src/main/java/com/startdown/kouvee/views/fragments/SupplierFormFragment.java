package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.supplier.SupplierContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.supplier.SupplierRequest;
import com.startdown.kouvee.presenters.SupplierPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link SupplierFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class SupplierFormFragment extends Fragment implements FormValidation, SupplierContract.View, ParentActionHandler {
    private static final String ARG_PARAM1 = "object";

    @BindView(R.id.toolbar)
    MaterialToolbar materialToolbar;

    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    @BindView(R.id.nameTL)
    TextInputLayout nameTL;

    @BindView(R.id.addressTL)
    TextInputLayout addressTL;

    @BindView(R.id.telephoneTL)
    TextInputLayout telephoneTL;

    boolean isEdit;

    // TODO: Rename and change types of parameters
    private Supplier object;

    SupplierPresenter presenter ;

    AlertDialog loadingDialog;

    SupplierContract.View previewView;

    public SupplierFormFragment() {
        // Required empty public constructor
    }
    public static SupplierFormFragment newInstance(Supplier supplierData, SupplierContract.View view) {
        SupplierFormFragment fragment = new SupplierFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, supplierData);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (Supplier) getArguments().getSerializable(ARG_PARAM1);
            isEdit = true;
        }

        new SupplierPresenter(this);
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
        return inflater.inflate(R.layout.fragment_supplier_form, container, false);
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

        if(object != null){
            nameTL.getEditText().setText(object.getName());
        }

        if(object != null){
            addressTL.getEditText().setText(object.getAddress());
        }

        if(object != null){
            telephoneTL.getEditText().setText(object.getTelephone());
        }
    }

    @Override
    public void reset() {
        nameTL.setError("");
        addressTL.setError("");
        telephoneTL.setError("");
    }

    @Override
    public boolean validation() {
        reset();

        boolean valid = true;
        String name = nameTL.getEditText().getText().toString();
        String address = addressTL.getEditText().getText().toString();
        String telephone = telephoneTL.getEditText().getText().toString();

        if(InputValidatorHelper.isNullOrEmpty(name)){
            nameTL.setError("Tidak boleh kosong");
            valid = false;
        }else if(name.length() > 20){
            nameTL.setError("Panjang tidak boleh melebihi 20");
            valid = false;
        }
        if(InputValidatorHelper.isNullOrEmpty(address)){
            addressTL.setError("Tidak boleh kosong");
            valid = false;
        }else if(address.length() > 20){
            addressTL.setError("Panjang tidak boleh melebihi 20");
            valid = false;
        }
        if(InputValidatorHelper.isNullOrEmpty(telephone)){
            telephoneTL.setError("Tidak boleh kosong");
            valid = false;
        }else if(telephone.length() > 20){
            telephoneTL.setError("Panjang tidak boleh melebihi 20");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {
        String name = nameTL.getEditText().getText().toString();
        String address = addressTL.getEditText().getText().toString();
        String telephone = telephoneTL.getEditText().getText().toString();
        if(validation()){
            hideKeyboard();
            loadingDialog.show();
            if(isEdit){
                presenter.update(this.object.getId(),SupplierRequest.builder().name(name).telephone(telephone).address(address).build());
            }else {
                presenter.store(SupplierRequest.builder().name(name).telephone(telephone).address(address).build());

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
    public void onStoreUpdateReady(BaseResponse<Supplier> response) {
        if(!isEdit){
            getFragmentManager().beginTransaction()
                    .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                    .replace(R.id.container, SupplierPreviewFragment.newInstance(response.getData()))
                    .addToBackStack("parent")
                    .commit();

        }else {
            getFragmentManager().popBackStack();
            previewView.onStoreUpdateReady(response);
        }
        loadingDialog.dismiss();
    }

    @Override
    public void setPresenter(SupplierPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onError(String msg) {
        loadingDialog.dismiss();
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }
}
