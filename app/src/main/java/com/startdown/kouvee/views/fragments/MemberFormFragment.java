package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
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
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.member.MemberContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.presenters.MemberPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.val;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MemberFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MemberFormFragment extends Fragment implements FormValidation, MemberContract.View, ParentActionHandler {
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

    @BindView(R.id.birthDateTL)
    TextInputEditText birthDateTL;

    boolean isEdit;

    // TODO: Rename and change types of parameters
    private User object;
    Date dateBirth;

    MemberPresenter presenter ;

    AlertDialog loadingDialog;

    MemberContract.View previewView;

    public MemberFormFragment() {
        // Required empty public constructor
    }
    public static MemberFormFragment newInstance(User memberData, MemberContract.View view) {
        MemberFormFragment fragment = new MemberFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, memberData);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (User) getArguments().getSerializable(ARG_PARAM1);
            isEdit = true;
        }

        new MemberPresenter(this);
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
        return inflater.inflate(R.layout.fragment_member_form, container, false);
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
                        Log.d("ivana",dateBirth.toString());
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

        if(object != null){
            nameTL.getEditText().setText(object.getName());
            addressTL.getEditText().setText(object.getAddress());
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
        if(address.length() > 150){
            addressTL.setError("Panjang Alamat tidak boleh melebihi 150");
            valid = false;
        }
        if(telephone.length() > 20){
            telephoneTL.setError("Panjang tidak boleh melebihi 20");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {
        String date = "";
        String name = nameTL.getEditText().getText().toString();
        String address = addressTL.getEditText().getText().toString();
        String telephone = telephoneTL.getEditText().getText().toString();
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
                        UserRequest.builder().name(name).address(address).telephone(telephone).birthDate(date).build());

            }else{
               presenter.store (UserRequest.builder().name(name).address(address).telephone(telephone).birthDate(date).build());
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
    public void onStoreUpdateReady(BaseResponse<User> response) {
        if(!isEdit){
            getFragmentManager().beginTransaction()
                    .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                    .replace(R.id.container, MemberPreviewFragment.newInstance(response.getData()))
                    .addToBackStack("parent")
                    .commit();

        }else {
            getFragmentManager().popBackStack();
            previewView.onStoreUpdateReady(response);
        }
        loadingDialog.dismiss();
    }

    @Override
    public void setPresenter(MemberPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onError(String msg) {
        loadingDialog.dismiss();
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }
}
