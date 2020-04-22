package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.service_price.ServicePriceContract;
import com.startdown.kouvee.contracts.service_transaction.ServiceTransactionContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.presenters.ServiceTransactionPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.ServiceCartActivity;
import com.startdown.kouvee.views.adapter.AnimalSpinnerAdapter;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.val;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ServiceTransactionFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */


public class ServiceTransactionFormFragment extends Fragment implements FormValidation, ServiceTransactionContract.View, ParentActionHandler {
    private static final String ARG_PARAM1 = "object";

    @BindView(R.id.toolbar)
    MaterialToolbar materialToolbar;

    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    @BindView(R.id.view_group)
    LinearLayout viewGroup;

    @BindView(R.id.nameTL)
    TextInputLayout name;

    @BindView(R.id.addressTL)
    TextInputLayout addressTL;

    @BindView(R.id.telephoneTL)
    TextInputLayout telephoneTL;

    @BindView(R.id.filled_exposed_dropdown3)
    AutoCompleteTextView nameTL;

    @BindView(R.id.datePickerTL)
    TextInputLayout birthDateTL;


    User user = null;
    Animal animal;


    boolean isEdit;
    boolean ready;

    // TODO: Rename and change types of parameters
    private ServicePrice object;
    Integer idAnimalSize;
    Integer idAnimalType;
    Integer idService;

    Date dateBirth;


    ServiceTransactionPresenter presenter ;

    AlertDialog loadingDialog;

    ServicePriceContract.View previewView;

    public ServiceTransactionFormFragment() {
        // Required empty public constructor
    }
    public static ServiceTransactionFormFragment newInstance(ServicePrice servicePrice, ServicePriceContract.View view) {
        ServiceTransactionFormFragment fragment = new ServiceTransactionFormFragment();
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

    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);
        loadingDialog = ProgressDialogAlert.create(getActivity());
        initView();
        new ServiceTransactionPresenter(this);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_service_transaction_form, container, false);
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

        birthDateTL.getEditText().setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                val builder = MaterialDatePicker.Builder.datePicker();
                val picker = builder.build();
                picker.show(getFragmentManager(), picker.toString());

                picker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override public void onPositiveButtonClick(Long selection) {
                        birthDateTL.getEditText().setText(picker.getHeaderText());
                        dateBirth = new Date(selection);
                    }
                });
            }
        });


//        sizeTL.setText("Pilih jenis hewan terlebih dahulu!");
//        sizeTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                AnimalSize size = (AnimalSize) adapterView.getItemAtPosition(i);
//                idAnimalSize = size.getId().intValue();
//                sizeTL.setText(size.getName());
//                priceTL.getEditText().setEnabled(true);
//                priceTL.getEditText().setText("");
//                priceTL.getEditText().setTextColor(Color.WHITE);
//            }
//        });
//
//        typeTL.setText("Pilih jenis service terlebih dahulu!");
//        typeTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                AnimalType type = (AnimalType) adapterView.getItemAtPosition(i);
//                idAnimalType = type.getId().intValue();
//                typeTL.setText(type.getName());
////                presenter.loadDataAnimalSize(Long.valueOf(idService),Long.valueOf(idAnimalType));
//            }
//        });

        nameTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                animal = (Animal) adapterView.getItemAtPosition(i);
                idService = animal.getId().intValue();
                nameTL.setText(animal.getName());
                viewGroup.setVisibility(View.VISIBLE);
                if(animal.getUser() != null){
                    user = animal.getUser();
                    name.getEditText().setText(user.getName());
                    telephoneTL.getEditText().setText(user.getTelephone());
                    addressTL.getEditText().setText(user.getAddress());
                    birthDateTL.getEditText().setText(Formatting.formatDate(user.getBirthDate()));

                    name.setEnabled(false);
                    telephoneTL.setEnabled(false);
                    addressTL.setEnabled(false);
                    birthDateTL.setEnabled(false);
                }else {

                    name.getEditText().setText("");
                    telephoneTL.getEditText().setText("");
                    addressTL.getEditText().setText("");
                    birthDateTL.getEditText().setText("");

                    name.setEnabled(true);
                    telephoneTL.setEnabled(true);
                    addressTL.setEnabled(true);
                    birthDateTL.setEnabled(true);
                }
//                presenter.loadDataAnimalType(service.getId());
            }
        });

//        priceTL.getEditText().setText("Pilih ukuran hewan terlebih dahulu!");
//        if(object != null){
//            priceTL.getEditText().setText(String.valueOf(object.getPrice()));
//        }
    }

    @Override
    public void reset() {
        name.setError("");
        addressTL.setError("");
        telephoneTL.setError("");
        birthDateTL.setError("");
    }

    @Override
    public boolean validation() {
        reset();

        boolean valid = true;
        String nameS = name.getEditText().getText().toString();
        String address = name.getEditText().getText().toString();
        String telp = telephoneTL.getEditText().getText().toString();
        String bd = birthDateTL.getEditText().getText().toString();

        if(InputValidatorHelper.isNullOrEmpty(nameS)){
            name.setError("Tidak boleh kosong");
            valid = false;
        }
        if(InputValidatorHelper.isNullOrEmpty(address)){
            addressTL.setError("Tidak boleh kosong");
            valid = false;
        }
        if(InputValidatorHelper.isNullOrEmpty(telp)){
            telephoneTL.setError("Tidak boleh kosong");
            valid = false;
        }
        if(InputValidatorHelper.isNullOrEmpty(bd)){
            birthDateTL.setError("Tidak boleh kosong");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {

        if(user != null){
            loadingDialog.show();
            presenter.next(animal);
        }else if( validation()){
            loadingDialog.show();
            String nameS = name.getEditText().getText().toString();
            String address = name.getEditText().getText().toString();
            String telp = telephoneTL.getEditText().getText().toString();

            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            String date = formatter.format(dateBirth);
            UserRequest userRequest = UserRequest.builder()
                    .address(address)
                    .telephone(telp)
                    .birthDate(date)
                    .name(nameS).build();

            presenter.next(animal, userRequest);
        }
//        String price = priceTL.getEditText().getText().toString();
//
//        if(validation()){
//            hideKeyboard();
//            loadingDialog.show();
//            if(isEdit){
//                presenter.update(this.object.getId(),
//                        ServicePriceRequest.builder().price(price).size(idAnimalSize).type(idAnimalType).service(idService).build());
//            }else {
//                Log.d("masuk: ","store");
//                presenter.store(ServicePriceRequest.builder().price(price).size(idAnimalSize).type(idAnimalType).service(idService).build());
//
//            }
//        }
    }

    private void hideKeyboard(){
        View view = this.getActivity().getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }


    @Override
    public void setPresenter(ServiceTransactionPresenter presenter) {
        this.presenter = presenter;
        loadingDialog.show();
        presenter.loadDataAnimal();
    }

    @Override
    public void onSubmitReady(BaseResponse<ServiceCart> cart) {

        loadingDialog.dismiss();
        startActivityForResult(new Intent(getActivity(), ServiceCartActivity.class), 1);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode){
            case 1:{
                if(resultCode == 1){
                    getFragmentManager().popBackStack();
                }
                break;
            }
        }
    }

    //    @Override
//    public void onReadyAnimalSize(final BaseResponse<List<AnimalSize>> data) {
//        new Handler().postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                AnimalSizeSpinnerAdapter adapter = new AnimalSizeSpinnerAdapter(getContext(),
//                        R.layout.dropdown_menu_popup_item1,
//                        data.getData());
//                sizeTL.setEnabled(true);
//                sizeTL.setText("");
//                sizeTL.setAdapter(adapter);
//                if( object!= null) {
//                    sizeTL.setText(object.getSize().getName());
//                    idAnimalSize = object.getSize().getId().intValue();
//                }
//            }
//        }, ready?20:300);
//    }

    @Override
    public void onReadyAnimals(BaseResponse<List<Animal>> data) {

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                AnimalSpinnerAdapter adapter = new AnimalSpinnerAdapter(getContext(),
                        R.layout.dropdown_menu_popup_item3,
                        data.getData());
                nameTL.setAdapter(adapter);
                if( object!= null) {
                    nameTL.setText(object.getService().getName());
                    idService = object.getService().getId().intValue();
                }
                loadingDialog.dismiss();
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
//        presenter.loadDataService();
    }
}
