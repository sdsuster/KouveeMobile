package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.procurement.ProcurementContract;
import com.startdown.kouvee.contracts.product.ProductContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.presenters.ProcurementPresenter;
import com.startdown.kouvee.presenters.ProductPresenter;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.MessageBoxDialog;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProcurementPreviewFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ProcurementPreviewFragment extends Fragment implements ParentActionHandler, ProcurementContract.View {

    private Procurement object;
    @BindView(R.id.noPOTV)
    TextView noPOTV;
    @BindView(R.id.totalTV)
    TextView totalTV;
    @BindView(R.id.totalProductTV)
    TextView totalProductTV;
    @BindView(R.id.supplierTV)
    TextView supplierTV;
    @BindView(R.id.supplierTTV)
    TextView supplierTTV;
    @BindView(R.id.createdByTV)
    TextView createdByTV;
    @BindView(R.id.updatedByTV)
    TextView updatedByTV;


    public static final String ARG_PARAM1 = "object";

    AlertDialog loadingDialog;

    ProcurementPresenter presenter;

    public ProcurementPreviewFragment() {
        // Required empty public constructor
        new ProcurementPresenter(this);
    }

    public static ProcurementPreviewFragment newInstance(Procurement procurement) {
        ProcurementPreviewFragment fragment = new ProcurementPreviewFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, procurement);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (Procurement) getArguments().getSerializable(ARG_PARAM1);
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);

        initView();
    }

    private void initView(){
        noPOTV.setText(object.getNoPO());
        totalTV.setText("Rp " + String.valueOf(object.getTotal()));
        totalProductTV.setText(String.valueOf(object.getTotalProduct()));
        supplierTTV.setText(String.valueOf(object.getSupplier().getTelephone()));
        supplierTV.setText(String.valueOf(object.getSupplier().getName()));
        createdByTV.setText(String.format("%s - %s", object.getCreatedBy(), Formatting.formatDate(object.getCreated())));
        updatedByTV.setText(String.format("%s - %s", object.getUpdatedBy(), Formatting.formatDate(object.getUpdated())));
        loadingDialog = ProgressDialogAlert.create(getActivity());
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_procurement_preview, container, false);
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
                .replace(R.id.container, ProcurementFormFragment.newInstance(object, this))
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
    public void setPresenter(ProcurementPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onStoreUpdateReady(BaseResponse<Procurement> response) {
        this.object = response.getData();
        initView();
    }

    @Override
    public void onDeleteReady(BaseResponse<Procurement> response) {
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
