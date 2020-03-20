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
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.contracts.animal_size.AnimalSizeContract;
import com.startdown.kouvee.contracts.animal_type.AnimalTypeContract;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.presenters.AnimalSizePresenter;
import com.startdown.kouvee.presenters.AnimalTypePresenter;
import com.startdown.kouvee.presenters.ProductPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.SupplierSpinnerAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProductFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */

public class ProductFormFragment  extends Fragment implements  FormValidation, ProductContract.View, ParentActionHandler{
    private static final String ARG_PARAM1 = "object";

    @BindView(R.id.toolbar)
    MaterialToolbar materialToolbar;

    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    @BindView(R.id.nameTL)
    TextInputLayout nameTL;

    @BindView(R.id.priceTL)
    TextInputLayout priceTL;

    @BindView(R.id.minimumTL)
    TextInputLayout minimumTL;

    @BindView(R.id.unitTL)
    TextInputLayout unitTL;

    @BindView(R.id.filled_exposed_dropdown)
    AutoCompleteTextView supplierTL;

    boolean isEdit;
    boolean ready;

    // TODO: Rename and change types of parameters
    private Product object;
    Integer idSupplier;

    ProductPresenter presenter ;

    AlertDialog loadingDialog;

    ProductContract.View previewView;

    public ProductFormFragment() {
        // Required empty public constructor
    }
    public static ProductFormFragment newInstance(Product product, ProductContract.View view) {
        ProductFormFragment fragment = new ProductFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, product);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (Product) getArguments().getSerializable(ARG_PARAM1);
            isEdit = true;
        };

        new ProductPresenter(this);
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
        return inflater.inflate(R.layout.fragment_product_form, container, false);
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



        if(object != null){
            nameTL.getEditText().setText(object.getName());
            priceTL.getEditText().setText(String.valueOf(object.getPrice()));
            minimumTL.getEditText().setText(String.valueOf(object.getMinimum()));
            unitTL.getEditText().setText(object.getUnit());
        }
    }

    @Override
    public void reset() {
        nameTL.setError("");
        priceTL.setError("");
        minimumTL.setError("");
        unitTL.setError("");
        supplierTL.setError("");
    }

    @Override
    public boolean validation() {
        reset();

        boolean valid = true;
        String name = nameTL.getEditText().getText().toString();
        Double price = Double.parseDouble(priceTL.getEditText().getText().toString());
        Integer minimum = Integer.parseInt(minimumTL.getEditText().getText().toString());
        String unit = unitTL.getEditText().getText().toString();

        if(InputValidatorHelper.isNullOrEmpty(name)){
            nameTL.setError("Tidak boleh kosong");
            priceTL.setError("Tidak Boleh Kosong");
            minimumTL.setError("Tidak Boleh Kosong");
            unitTL.setError("Tidak Boleh Kosong");
            valid = false;
        }else if(name.length() > 20){
            nameTL.setError("Panjang tidak boleh melebihi 20");
            valid = false;
        }else if(minimum < 0){
            minimumTL.setError("Tidak boleh kurang dari 0");
            valid = false;
        } else if(price < 0){
            priceTL.setError("Tidak boleh kurang dari 0");
            valid = false;
        }else if(unit.length() > 20){
            unitTL.setError("Panjang tidak boleh melebihi 20");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {
        String name = nameTL.getEditText().getText().toString();
        Double price = Double.parseDouble(priceTL.getEditText().getText().toString());
        Integer minimum = Integer.parseInt(minimumTL.getEditText().getText().toString());
        String unit = unitTL.getEditText().getText().toString();

        if(validation()){
            hideKeyboard();
            loadingDialog.show();
            if(isEdit){
                presenter.update(this.object.getId(),
                        ProductRequest.builder().name(name).price(price).minimum(minimum).unit(unit).supplier(idSupplier).build());
            }else {
                presenter.store(ProductRequest.builder().name(name).price(price).minimum(minimum).unit(unit).supplier(idSupplier).build());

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
    public void onStoreUpdateReady(BaseResponse<Product> response) {
        if(!isEdit){
            getFragmentManager().beginTransaction()
                    .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                    .replace(R.id.container, ProductPreviewFragment.newInstance(response.getData()))
                    .addToBackStack("parent")
                    .commit();

        }else {
            getFragmentManager().popBackStack();
            previewView.onStoreUpdateReady(response);
        }
        loadingDialog.dismiss();
    }

    @Override
    public void setPresenter(ProductPresenter presenter) {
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

