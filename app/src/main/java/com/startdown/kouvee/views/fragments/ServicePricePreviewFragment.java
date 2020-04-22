package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.service_price.ServicePriceContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.presenters.ServicePricePresenter;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.MessageBoxDialog;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ServicePricePreviewFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ServicePricePreviewFragment  extends Fragment implements ParentActionHandler, ServicePriceContract.View{
    private ServicePrice object;
    @BindView(R.id.nameTV)
    TextView nameTV;
    @BindView(R.id.typeTV)
    TextView typeTV;
    @BindView(R.id.sizeTV)
    TextView sizeTV;
    @BindView(R.id.priceTV)
    TextView priceTV;
    @BindView(R.id.createdByTV)
    TextView createdByTV;
    @BindView(R.id.updatedByTV)
    TextView updatedByTV;


    public static final String ARG_PARAM1 = "object";

    AlertDialog loadingDialog;

    ServicePricePresenter presenter;

    public ServicePricePreviewFragment() {
        // Required empty public constructor
        new ServicePricePresenter(this);
    }

    public static ServicePricePreviewFragment newInstance(ServicePrice servicePrice) {
      ServicePricePreviewFragment fragment = new ServicePricePreviewFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, servicePrice);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (ServicePrice) getArguments().getSerializable(ARG_PARAM1);
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);
        initView();
    }

    private void initView(){

        nameTV.setText(object.getService().getName());
        sizeTV.setText(object.getSize().getName());
        typeTV.setText(object.getType().getName());
        priceTV.setText("Rp " + String.valueOf(object.getPrice()));
        createdByTV.setText(String.format("%s - %s", object.getCreatedBy(), Formatting.formatDate(object.getCreated())));
        updatedByTV.setText(String.format("%s - %s", object.getUpdatedBy(), Formatting.formatDate(object.getUpdated())));
        loadingDialog = ProgressDialogAlert.create(getActivity());
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_service_price_preview, container, false);
    }

    @Override
    public int customMenu() {
        return R.menu.preview_action_menu;
    }

    @Override
    public void onMenuClick(MenuItem menuItem) {
        switch (menuItem.getItemId()){
            case R.id.action_delete:{
                delete();
                break;
            }
            case R.id.action_edit:{
                edit();
                break;
            }
        }
    }

    private void edit(){
        getFragmentManager().beginTransaction()
                .setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_left,
                        R.anim.slide_out_right, R.anim.slide_in_right)
                .replace(R.id.container, ServicePriceFormFragment.newInstance(object, this))
                .addToBackStack(null)
                .commit();


        BottomAppBar appBar = getActivity().findViewById(R.id.bar);
        appBar.getMenu().clear();
    }

    private void delete(){
        MessageBoxDialog alertDialog = MessageBoxDialog.builder(getContext())
                .setTitle("Menghapus Item")
                .setMessage("Apakah Anda yakin ingin menghapus item ini?")
                .setButton(MessageBoxDialog.BUTTON_OK, "Yakin", view -> {
                    loadingDialog.show();
                    presenter.delete(object.getId());
                }, getActivity().getResources().getColor(R.color.colorError))
                .setButton(MessageBoxDialog.BUTTON_NO, "Tidak", view -> {

                });
        alertDialog.create();
        alertDialog.show();
    }

    @Override
    public void setPresenter(ServicePricePresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onStoreUpdateReady(BaseResponse<ServicePrice> response) {
        this.object = response.getData();
        initView();
    }

    @Override
    public void onDeleteReady(BaseResponse<ServicePrice> response) {
        loadingDialog.dismiss();
        getFragmentManager().popBackStack();
    }

    @Override
    public void onError(String msg) {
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


