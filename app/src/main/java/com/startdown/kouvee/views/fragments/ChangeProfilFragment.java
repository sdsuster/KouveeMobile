package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.squareup.picasso.MemoryPolicy;
import com.squareup.picasso.NetworkPolicy;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.user.UserContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.ChangePasswordRequest;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.models.user.UserRequest;
import com.startdown.kouvee.presenters.UserPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.utils.Session;
import com.startdown.kouvee.views.MainActivity;
import com.startdown.kouvee.views.PhotoUtilityActivity;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.val;

import static android.app.Activity.RESULT_OK;

public class ChangeProfilFragment extends Fragment implements FormValidation, ParentActionHandler, UserContract.View {
    private static final String ARG_PARAM1 = "object";



    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    @BindView(R.id.logOutBTN)
    MaterialButton logOutBTN;

//    @BindView(R.id.emailTV)
//    TextView emailTV;
//
//    @BindView(R.id.usernameTV)
//    TextView usernameTV;

    @BindView(R.id.nameTL)
    TextInputLayout nameTL;

    @BindView(R.id.addressTL)
    TextInputLayout addressTL;

    @BindView(R.id.telephoneTL)
    TextInputLayout telephoneTL;

    @BindView(R.id.birthDateTL)
    TextInputEditText birthDateTL;

    @BindView(R.id.browsePhoto)
    MaterialButton browsePhotoButton;

    @BindView(R.id.photo)
    ImageView photoUser;

    // TODO: Rename and change types of parameters
    private User object;
    Date dateBirth;

    UserPresenter presenter ;

    AlertDialog loadingDialog;

    UserContract.View previewView;

    public ChangeProfilFragment() {
        // Required empty public constructor
        new UserPresenter(this);
    }

    public static ChangeProfilFragment newInstance(User user, UserContract.View view) {
        ChangeProfilFragment fragment = new ChangeProfilFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, user);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (User) getArguments().getSerializable(ARG_PARAM1);
        };

        new UserPresenter(this);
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
        return inflater.inflate(R.layout.fragment_change_profil, container, false);
    }

    private void initView(){

        saveBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                submit();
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

        logOutBTN.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View view) {
                logout();
            }
        });

        browsePhotoButton.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View view) {
                startActivityForResult(new Intent(getActivity(), PhotoUtilityActivity.class), UPLOADIMAGE_CODE);
            }
        });
        Picasso.get().load(R.drawable.ic_image_black_24dp).into(photoUser);

        if(object != null){
//            usernameTV.setText(String.valueOf(object.getUsername()));
//            emailTV.setText(String.valueOf(object.getEmail()));
            nameTL.getEditText().setText(object.getName());
            addressTL.getEditText().setText(object.getAddress());
            telephoneTL.getEditText().setText(object.getTelephone());
            if (object.getPhotoUrl() != null && !object.getPhotoUrl().equalsIgnoreCase("")) {
                if(selectedImage == null){
                    Picasso.get().load(Formatting.getServerImgUrl(object.getPhotoUrl()))
                            .memoryPolicy(MemoryPolicy.NO_CACHE)
                            .networkPolicy(NetworkPolicy.NO_CACHE).into(photoUser);
                }else{

                    Picasso.get().load(selectedImage)
                            .resize(500, 500).
                            centerCrop().into(photoUser);
                }
            } else {
                Picasso.get().load(R.drawable.ic_image_black_24dp).into(photoUser);
            }
        }
        loadingDialog = ProgressDialogAlert.create(getActivity());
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
        nameTL.setError("");
        addressTL.setError("");
        telephoneTL.setError("");
    }

    public void resetTL(){
        nameTL.getEditText().setText("");
        addressTL.getEditText().setText("");
        telephoneTL.getEditText().setText("");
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
            presenter.update(UserRequest.builder().name(name).address(address).telephone(telephone).build(), selectedImage);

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

    private void logout(){
        Session.logout();
        startActivity(new Intent(getContext(), MainActivity.class));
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
        presenter.start();
        presenter.loadDataMe();
    }
    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {

            BottomAppBar appBar = getActivity().findViewById(R.id.bar);
            appBar.getMenu().clear();
        }
    }
    @Override
    public void onStoreUpdateReady(BaseResponse<User> response) {
        this.object = response.getData();
        loadingDialog.dismiss();
        initView();
    }

        private final int UPLOADIMAGE_CODE = 1;
        Uri selectedImage = null;

        @Override
        public void onActivityResult ( int requestCode, int resultCode, @Nullable Intent data){

            switch (requestCode) {
                case UPLOADIMAGE_CODE: {
                    if (resultCode == RESULT_OK) {
                        String path = data.getStringExtra(PhotoUtilityActivity.RESPONSE_STR);
                        if (path != null || !path.isEmpty()) {
                            selectedImage = Uri.fromFile(new File(path));
                        }

                    }
                }
            }
            super.onActivityResult(requestCode, resultCode, data);
        }
    }