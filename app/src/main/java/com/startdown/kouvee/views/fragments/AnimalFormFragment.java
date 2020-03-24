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
import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.contracts.animal.AnimalContract;
import com.startdown.kouvee.contracts.animal_size.AnimalSizeContract;
import com.startdown.kouvee.contracts.animal_type.AnimalTypeContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.animal.AnimalRequest;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.presenters.AnimalPresenter;
import com.startdown.kouvee.presenters.AnimalSizePresenter;
import com.startdown.kouvee.presenters.AnimalTypePresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.AnimalSizeSpinnerAdapter;
import com.startdown.kouvee.views.adapter.AnimalTypeSpinnerAdapter;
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
 * Use the {@link AnimalFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */

public class AnimalFormFragment  extends Fragment implements  FormValidation, AnimalContract.View, ParentActionHandler{
    private static final String ARG_PARAM1 = "object";

    @BindView(R.id.toolbar)
    MaterialToolbar materialToolbar;

    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    @BindView(R.id.nameTL)
    TextInputLayout nameTL;

    @BindView(R.id.birthDateTL)
    TextInputEditText birthDateTL;

    @BindView(R.id.filled_exposed_dropdown1)
    AutoCompleteTextView sizeTL;

    @BindView(R.id.filled_exposed_dropdown2)
    AutoCompleteTextView typeTL;

    @BindView(R.id.filled_exposed_dropdown3)
    AutoCompleteTextView userTL;

    boolean isEdit;
    boolean ready;

    // TODO: Rename and change types of parameters
    private Animal object;
    Integer idAnimalSize;
    Integer idAnimalType;
    Integer idUser;
    Date dateBirth;

    AnimalPresenter presenter ;

    AlertDialog loadingDialog;

    AnimalContract.View previewView;

    public AnimalFormFragment() {
        // Required empty public constructor
    }
    public static AnimalFormFragment newInstance(Animal animal, AnimalContract.View view) {
        AnimalFormFragment fragment = new AnimalFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, animal);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (Animal) getArguments().getSerializable(ARG_PARAM1);
            isEdit = true;
        };

        new AnimalPresenter(this);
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
        return inflater.inflate(R.layout.fragment_animal_form, container, false);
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

        birthDateTL.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("BirthDate", "IN HERE");
                val builder = MaterialDatePicker.Builder.datePicker();
                val picker = builder.build();
                picker.show(getFragmentManager(), picker.toString());

                picker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Long>() {
                    @Override public void onPositiveButtonClick(Long selection) {
                        birthDateTL.setText(picker.getHeaderText());
                        dateBirth = new Date(selection * 1000);
                        Log.d("mima",dateBirth.toString());
                    }
                });
            }
        });


        saveBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                submit();
            }
        });

        sizeTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                AnimalSize size = (AnimalSize) adapterView.getItemAtPosition(i);
                idAnimalSize = size.getId().intValue();
                sizeTL.setText(size.getName());
            }
        });

        typeTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                AnimalType type = (AnimalType) adapterView.getItemAtPosition(i);
                idAnimalType = type.getId().intValue();
                typeTL.setText(type.getName());
            }
        });

        userTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                User user = (User) adapterView.getItemAtPosition(i);
                idUser = user.getId().intValue();
                userTL.setText(user.getUsername());
            }
        });



        if(object != null){
            nameTL.getEditText().setText(object.getName());
        }
    }

    @Override
    public void reset() {
        nameTL.setError("");
        sizeTL.setError("");
        typeTL.setError("");
        userTL.setError("");
    }

    @Override
    public boolean validation() {
        reset();

        boolean valid = true;
        String name = nameTL.getEditText().getText().toString();

        if(InputValidatorHelper.isNullOrEmpty(name)){
            nameTL.setError("Tidak boleh kosong");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {
        String date = "";
        String name = nameTL.getEditText().getText().toString();
        String birthDate = birthDateTL.getText().toString();
        try {
            Date birtdate =new SimpleDateFormat("dd MMM yyyy").parse(birthDate);
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            date = formatter.format(birtdate);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        if(validation()){
            hideKeyboard();
            loadingDialog.show();
            if(isEdit){
                presenter.update(this.object.getId(),
                        AnimalRequest.builder().name(name).size(idAnimalSize).type(idAnimalType).user(idUser).birthDate(date).build());
            }else {
                presenter.store(AnimalRequest.builder().name(name).size(idAnimalSize).type(idAnimalType).user(idUser).birthDate(date).build());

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
    public void onStoreUpdateReady(BaseResponse<Animal> response) {
        if(!isEdit){
            getFragmentManager().beginTransaction()
                    .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                    .replace(R.id.container, AnimalPreviewFragment.newInstance(response.getData()))
                    .addToBackStack("parent")
                    .commit();

        }else {
            getFragmentManager().popBackStack();
            previewView.onStoreUpdateReady(response);
        }
        loadingDialog.dismiss();
    }

    @Override
    public void setPresenter(AnimalPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onReadyUser(final BaseResponse<List<User>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                UserSpinnerAdapter adapter = new UserSpinnerAdapter(getContext(),
                        R.layout.dropdown_menu_popup_item3,
                        data.getData());
                userTL.setAdapter(adapter);
                if( object!= null) {
                    userTL.setText(object.getUser().getUsername());
                    idUser = object.getUser().getId().intValue();
                }
            }
        }, ready?20:300);
    }

    @Override
    public void onReadyAnimalSize(final BaseResponse<List<AnimalSize>> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                AnimalSizeSpinnerAdapter adapter = new AnimalSizeSpinnerAdapter(getContext(),
                        R.layout.dropdown_menu_popup_item1,
                        data.getData());
                sizeTL.setAdapter(adapter);
                if( object!= null) {
                    sizeTL.setText(object.getSize().getName());
                    idAnimalSize = object.getSize().getId().intValue();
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
        presenter.loadDataUser();
        presenter.loadDataAnimalSize();
        presenter.loadDataAnimalType();
    }
}

