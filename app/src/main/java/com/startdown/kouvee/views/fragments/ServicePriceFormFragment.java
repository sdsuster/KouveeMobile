package com.startdown.kouvee.views.fragments;

import androidx.fragment.app.Fragment;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.service_price.ServicePriceContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_price.ServicePriceRequest;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.presenters.AnimalPresenter;
import com.startdown.kouvee.presenters.ServicePricePresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.AnimalSizeSpinnerAdapter;
import com.startdown.kouvee.views.adapter.AnimalTypeSpinnerAdapter;
import com.startdown.kouvee.views.adapter.ServicePriceSpinnerAdapter;
import com.startdown.kouvee.views.adapter.UserSpinnerAdapter;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ServicePriceFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */


public class ServicePriceFormFragment extends Fragment implements FormValidation, ServicePriceContract.View, ParentActionHandler {
    private static final String ARG_PARAM1 = "object";

    @BindView(R.id.toolbar)
    MaterialToolbar materialToolbar;

    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    @BindView(R.id.priceTL)
    TextInputLayout priceTL;

    @BindView(R.id.filled_exposed_dropdown3)
    AutoCompleteTextView nameTL;

    @BindView(R.id.filled_exposed_dropdown1)
    AutoCompleteTextView sizeTL;

    @BindView(R.id.filled_exposed_dropdown2)
    AutoCompleteTextView typeTL;


    boolean isEdit;
    boolean ready;

    // TODO: Rename and change types of parameters
    private ServicePrice object;
    Integer idAnimalSize;
    Integer idAnimalType;
    Integer idService;


    ServicePricePresenter presenter ;

    AlertDialog loadingDialog;

    ServicePriceContract.View previewView;

    public ServicePriceFormFragment() {
        // Required empty public constructor
    }
    public static ServicePriceFormFragment newInstance(ServicePrice servicePrice, ServicePriceContract.View view) {
        ServicePriceFormFragment fragment = new ServicePriceFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, servicePrice);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (ServicePrice) getArguments().getSerializable(ARG_PARAM1);
            isEdit = true;
        };

        new ServicePricePresenter(this);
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
        return inflater.inflate(R.layout.fragment_service_price_form, container, false);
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

        sizeTL.setText("Pilih jenis hewan terlebih dahulu!");
        sizeTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                AnimalSize size = (AnimalSize) adapterView.getItemAtPosition(i);
                idAnimalSize = size.getId().intValue();
                sizeTL.setText(size.getName());
                priceTL.getEditText().setEnabled(true);
                priceTL.getEditText().setText("");
                priceTL.getEditText().setTextColor(Color.WHITE);
            }
        });

        typeTL.setText("Pilih jenis layanan terlebih dahulu!");
        typeTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                AnimalType type = (AnimalType) adapterView.getItemAtPosition(i);
                idAnimalType = type.getId().intValue();
                typeTL.setText(type.getName());
                presenter.loadDataAnimalSize(Long.valueOf(idService),Long.valueOf(idAnimalType));
            }
        });

        nameTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Service service = (Service) adapterView.getItemAtPosition(i);
                idService = service.getId().intValue();
                nameTL.setText(service.getName());
                presenter.loadDataAnimalType(service.getId());
            }
        });

        priceTL.getEditText().setText("Pilih ukuran hewan terlebih dahulu!");
        if(object != null){
            nameTL.setEnabled(false);
            typeTL.setEnabled(false);
            sizeTL.setEnabled(false);
            nameTL.setText(object.getService().getName());
            typeTL.setText(object.getType().getName());
            sizeTL.setText(object.getSize().getName());
            idService = object.getService().getId().intValue();
            idAnimalSize = object.getSize().getId().intValue();
            idAnimalType = object.getType().getId().intValue();
            priceTL.getEditText().setEnabled(true);
            priceTL.getEditText().setText(String.valueOf(object.getPrice()));
        }
    }

    @Override
    public void reset() {
        nameTL.setError("");
        sizeTL.setError("");
        typeTL.setError("");
        priceTL.setError("");
    }

    @Override
    public boolean validation() {
        reset();

        boolean valid = true;
        String price = priceTL.getEditText().getText().toString();

        if(InputValidatorHelper.isNullOrEmpty(price)){
            priceTL.setError("Tidak boleh kosong");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {

        String price = priceTL.getEditText().getText().toString();

        if(validation()){
            hideKeyboard();
            loadingDialog.show();
            if(isEdit){
                presenter.update(this.object.getId(),
                        ServicePriceRequest.builder().price(price).size(idAnimalSize).type(idAnimalType).service(idService).build());
            }else {
                presenter.store(ServicePriceRequest.builder().price(price).size(idAnimalSize).type(idAnimalType).service(idService).build());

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
    public void onStoreUpdateReady(BaseResponse<ServicePrice> response) {
        if(!isEdit){
            getFragmentManager().beginTransaction()
                    .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                    .replace(R.id.container, ServicePricePreviewFragment.newInstance(response.getData()))
                    .addToBackStack("parent")
                    .commit();

        }else {
            getFragmentManager().popBackStack();
            previewView.onStoreUpdateReady(response);
        }
        loadingDialog.dismiss();
    }

    @Override
    public void setPresenter(ServicePricePresenter presenter) {
        this.presenter = presenter;
    }


    @Override
    public void onReadyAnimalSize(final BaseResponse<List<AnimalSize>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                AnimalSizeSpinnerAdapter adapter = new AnimalSizeSpinnerAdapter(getContext(),
                        R.layout.dropdown_menu_popup_item1,
                        data.getData());
                sizeTL.setEnabled(true);
                sizeTL.setText("");
                sizeTL.setAdapter(adapter);
                if( object!= null) {
                    sizeTL.setText(object.getSize().getName());
                    idAnimalSize = object.getSize().getId().intValue();
                }
            }
        }, ready?20:300);
    }

    public void onReadyService(final BaseResponse<List<Service>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                ServicePriceSpinnerAdapter adapter = new ServicePriceSpinnerAdapter(getContext(),
                        R.layout.dropdown_menu_popup_item3,
                        data.getData());
                nameTL.setAdapter(adapter);
                if( object!= null) {
                    nameTL.setText(object.getService().getName());
                    idService = object.getService().getId().intValue();
                }
            }
        }, ready?20:300);
    }

    @Override
    public void onReadyAnimalType(final BaseResponse<List<AnimalType>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                AnimalTypeSpinnerAdapter adapter = new AnimalTypeSpinnerAdapter(getContext(),
                        R.layout.dropdown_menu_popup_item2,
                        data.getData());
                typeTL.setEnabled(true);
                typeTL.setText("");
                typeTL.setAdapter(adapter);
                if( object!= null) {
                    typeTL.setText(object.getType().getName());
                    idAnimalType = object.getType().getId().intValue();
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
        if(!isEdit){
            presenter.loadDataService();
        }
    }
}
