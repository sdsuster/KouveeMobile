package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import android.widget.ImageView;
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
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.api.animal_type.AnimalTypeService;
import com.startdown.kouvee.contracts.animal_size.AnimalSizeContract;
import com.startdown.kouvee.contracts.animal_type.AnimalTypeContract;
import com.startdown.kouvee.contracts.member.MemberContract;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.contracts.user.UserContract;
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_size.AnimalSizeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animal_type.AnimalTypeRequest;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product.ProductRequest;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.presenters.AnimalSizePresenter;
import com.startdown.kouvee.presenters.AnimalTypePresenter;
import com.startdown.kouvee.presenters.MemberPresenter;
import com.startdown.kouvee.presenters.ProductPresenter;
import com.startdown.kouvee.presenters.UserPresenter;
import com.startdown.kouvee.utils.FormValidation;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.InputValidatorHelper;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.PhotoUtilityActivity;
import com.startdown.kouvee.views.adapter.SupplierSpinnerAdapter;

import java.io.File;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

import static android.app.Activity.RESULT_OK;
import static androidx.constraintlayout.widget.Constraints.TAG;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ChangeRoleFormFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ChangeRoleFormFragment extends Fragment implements  FormValidation, ParentActionHandler,MemberContract.View{
    private static final String ARG_PARAM1 = "object";

    @BindView(R.id.toolbar)
    MaterialToolbar materialToolbar;


    @BindView(R.id.filled_exposed_dropdown)
    AutoCompleteTextView roleTL;
    @BindView(R.id.saveBTN)
    MaterialButton saveBTN;

    // TODO: Rename and change types of parameters
    private User object;

    MemberPresenter presenter ;

    AlertDialog loadingDialog;

    String selectedRole;

    private MemberContract.View previewView;

    public ChangeRoleFormFragment() {
        // Required empty public constructor
    }
    public static ChangeRoleFormFragment newInstance(User memberData, MemberContract.View view) {
        ChangeRoleFormFragment fragment = new  ChangeRoleFormFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, memberData);
        fragment.setArguments(args);
        fragment.previewView = view;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        object = (User) getArguments().getSerializable(ARG_PARAM1);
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
        return inflater.inflate(R.layout.fragment_change_role_form, container, false);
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

        String[] roles = { "Owner", "Cashier", "Customer Service" };
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(getContext(), R.layout.dropdown_menu_popup_item3, roles);
        adapter.setDropDownViewResource(R.layout.dropdown_menu_popup_item3);
        roleTL.setAdapter(adapter);

        roleTL.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String selectedRole = adapterView.getItemAtPosition(i).toString();
            }
        });
    }

    @Override
    public void reset() {
        roleTL.setError("");
    }

    @Override
    public boolean validation() {
        reset();

        boolean valid = true;

        String role = roleTL.getText().toString();

        if(InputValidatorHelper.isNullOrEmpty(role)){
            roleTL.setError("Tidak boleh kosong");
            valid = false;
        }
        return valid;
    }

    @Override
    public void submit() {

        String role = roleTL.getText().toString();

        if(validation()){
            hideKeyboard();
            loadingDialog.show();

            presenter.changeRole(this.object.getId(),role);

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
        getFragmentManager().beginTransaction()
                .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                .replace(R.id.container, new MasterMemberFragment())
                .commit();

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

    @Override
    public void onResume() {
        super.onResume();
    }
}

