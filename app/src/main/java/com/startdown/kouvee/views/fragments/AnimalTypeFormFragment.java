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
import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.contracts.animal_type.AnimalTypeContract;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.presenters.AnimalTypePresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link AnimalTypeFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */

public class AnimalTypeFormFragment extends Fragment implements  FormValidation, AnimalTypeContract.View, ParentActionHandler {
        private static final String ARG_PARAM1 = "object";

        @BindView(R.id.toolbar)
        MaterialToolbar materialToolbar;

        @BindView(R.id.saveBTN)
        MaterialButton saveBTN;

        @BindView(R.id.nameTL)
        TextInputLayout nameTL;

        boolean isEdit;

        // TODO: Rename and change types of parameters
        private AnimalType object;

        AnimalTypePresenter presenter ;

        AlertDialog loadingDialog;

        AnimalTypeContract.View previewView;

        public AnimalTypeFormFragment() {
            // Required empty public constructor
        }
    public static AnimalTypeFormFragment newInstance(AnimalType animalType, AnimalTypeContract.View view) {
        AnimalTypeFormFragment fragment = new AnimalTypeFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, animalType);
        fragment.setArguments(args);

        fragment.previewView = view;
        return fragment;
    }

        @Override
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            if (getArguments() != null) {
                object = (AnimalType) getArguments().getSerializable(ARG_PARAM1);
                isEdit = true;
            }

            new AnimalTypePresenter(this);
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
            return inflater.inflate(R.layout.fragment_animal_type_form, container, false);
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
        }

        @Override
        public void reset() {
            nameTL.setError("");
        }

        @Override
        public boolean validation() {
            reset();

            boolean valid = true;
            String name = nameTL.getEditText().getText().toString();

            if(InputValidatorHelper.isNullOrEmpty(name)){
                nameTL.setError("Tidak boleh kosong");
                valid = false;
            }else if(name.length() > 20){
                nameTL.setError("Panjang tidak boleh melebihi 20");
                valid = false;
            }
            return valid;
        }

        @Override
        public void submit() {
            String name = nameTL.getEditText().getText().toString();
            if(validation()){
                hideKeyboard();
                loadingDialog.show();
                if(isEdit){
                    presenter.update(this.object.getId(),
                            AnimalTypeRequest.builder().name(name).build());
                }else {
                    presenter.store(AnimalTypeRequest.builder().name(name).build());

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
        public void onStoreUpdateReady(BaseResponse<AnimalType> response) {
            if(!isEdit){
                getFragmentManager().beginTransaction()
                        .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                        .replace(R.id.container, AnimalTypePreviewFragment.newInstance(response.getData()))
                        .addToBackStack("parent")
                        .commit();

            }else {
                getFragmentManager().popBackStack();
                previewView.onStoreUpdateReady(response);
            }
            loadingDialog.dismiss();
        }

        @Override
        public void setPresenter(AnimalTypePresenter presenter) {
            this.presenter = presenter;
        }

        @Override
        public void onError(String msg) {
            loadingDialog.dismiss();
            Snackbar.make(getView(), msg, BaseTransientBottomBar.LENGTH_LONG)
                    .show();
        }
    }

