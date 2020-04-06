package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputLayout;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.animal_size.AnimalSizeContract;
import com.startdown.kouvee.contracts.user.UserContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.user.ChangePasswordRequest;
import com.startdown.kouvee.presenters.UserPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ChangePasswordFragment extends Fragment implements FormValidation, ParentActionHandler, UserContract.View {
    @BindView(R.id.oldPassword)
    TextInputLayout oldPassTL;
    @BindView(R.id.newPassword)
    TextInputLayout newPassTL;
    @BindView(R.id.confirmNewPassword)
    TextInputLayout confirmPassTL;

    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    AlertDialog loadingDialog;

    UserPresenter presenter;

    public ChangePasswordFragment() {
        // Required empty public constructor
        new UserPresenter(this);
    }

    public static ChangePasswordFragment newInstance() {
        ChangePasswordFragment fragment = new  ChangePasswordFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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
        return inflater.inflate(R.layout.fragment_change_password, container, false);
    }

    private void initView(){

        saveBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                submit();
            }
        });

    }

    @Override
    public int customMenu() {
        return R.menu.preview_action_menu;
    }

    @Override
    public void onMenuClick(MenuItem menuItem) {
        switch (menuItem.getItemId()){
            case R.id.action_delete:{
                break;
            }
            case R.id.action_edit:{
                break;
            }
        }
    }

    @Override
    public void reset() {
        oldPassTL.setError("");
        newPassTL.setError("");
        confirmPassTL.setError("");
    }

    public void resetTL(){
        oldPassTL.getEditText().setText("");
        newPassTL.getEditText().setText("");
        confirmPassTL.getEditText().setText("");
    }


    @Override
    public boolean validation() {
        reset();

        boolean valid = true;
        String oldPass = oldPassTL.getEditText().getText().toString();
        String newPass = newPassTL.getEditText().getText().toString();
        String confirmPass = confirmPassTL.getEditText().getText().toString();

        if(InputValidatorHelper.isNullOrEmpty(oldPass)){
            oldPassTL.setError("Tidak boleh kosong");
            valid = false;
        }
        if(InputValidatorHelper.isNullOrEmpty(newPass)){
            newPassTL.setError("Tidak boleh kosong");
            valid = false;
        }
        if(InputValidatorHelper.isNullOrEmpty(confirmPass)){
            confirmPassTL.setError("Tidak boleh kosong");
            valid = false;
        } else if(!confirmPass.equalsIgnoreCase(newPass)){
            confirmPassTL.setError("Konfirmasi password tidak sesuai");
            valid = false;
        }

        return valid;
    }

    @Override
    public void submit() {
        String oldPass = oldPassTL.getEditText().getText().toString();
        String newPass = newPassTL.getEditText().getText().toString();
        String confirmPass = confirmPassTL.getEditText().getText().toString();
        if(validation()){
            hideKeyboard();
            loadingDialog.show();
            presenter.changePassword(ChangePasswordRequest.builder().currentPass(oldPass).newPass(newPass).confirmPass(confirmPass).build());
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
    public void setPresenter(UserPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onError(String msg) {
        loadingDialog.dismiss();
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void onSuccess(String msg) {
        reset();
        resetTL();
        loadingDialog.dismiss();
        Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public boolean isPopAll() {
        return false;
    }

    @Override
    public void onResume() {
        super.onResume();
        BottomAppBar appBar = getActivity().findViewById(R.id.bar);
        appBar.replaceMenu(customMenu());
    }
    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if(hidden){

            BottomAppBar appBar = getActivity().findViewById(R.id.bar);
            appBar.getMenu().clear();
        }
    }
}
