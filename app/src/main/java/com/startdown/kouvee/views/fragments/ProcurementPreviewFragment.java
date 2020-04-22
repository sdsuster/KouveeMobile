package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ethanhua.skeleton.RecyclerViewSkeletonScreen;
import com.ethanhua.skeleton.Skeleton;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.procurement.ProcurementContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.presenters.ProcurementPresenter;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.MessageBoxDialog;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.DetailProcurementAdapter;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProcurementPreviewFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ProcurementPreviewFragment extends Fragment implements ParentActionHandler, OnAdapterItemClickListener<DetailProcurementAdapter.ViewHolder, DetailProcurement>,ProcurementContract.View {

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
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    boolean ready;

    public static final String ARG_PARAM1 = "object";

    AlertDialog loadingDialog;

    ProcurementPresenter presenter;

    DetailProcurementAdapter detailProcurementAdapter;

    RecyclerViewSkeletonScreen skeleton;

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
        initRecyclerView();
    }

    private void initRecyclerView(){
        this.detailProcurementAdapter = new DetailProcurementAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(detailProcurementAdapter);
        skeleton();
    }


    private void skeleton(){
        skeleton = Skeleton.bind(recyclerView).adapter(detailProcurementAdapter)
                .load(R.layout.product_card)
                .show();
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
        return R.menu.preview_action_procurement;
    }

    @Override
    public void onMenuClick(MenuItem menuItem) {
        switch (menuItem.getItemId()){
            case R.id.action_verify:{
                verify();
                break;
            }
            case R.id.action_print:{
                print();
                break;
            }
        }
    }

    @Override
    public void onClick(DetailProcurementAdapter.ViewHolder obj, DetailProcurement detailProcurement, int position) {
//        FragmentManager fragmentManager = getFragmentManager();
//        FragmentTransaction transaction = fragmentManager.beginTransaction();
//
//        ProductPreviewFragment fragment = ProductPreviewFragment.newInstance(product);
//
//        fragment.setSharedElementEnterTransition(new MasterProductFragment.DetailsTransition());
//        fragment.setEnterTransition(new Fade());
//        setExitTransition(new Fade());
//        fragment.setSharedElementReturnTransition(new MasterProductFragment.DetailsTransition());
//
//        fragment.setAllowReturnTransitionOverlap(true);
//
//        transaction.addSharedElement(obj.nameTV, getString(R.string.product_name_transition));
//        transaction.addSharedElement(obj.priceTV, getString(R.string.product_price_transition));
//        transaction.addSharedElement(obj.stockTV, getString(R.string.product_stock_transition));
//        transaction.addSharedElement(obj.supplierTV, getString(R.string.product_supplier_transition));
//        transaction.replace(R.id.container,  fragment);
//        transaction.addToBackStack(getTag());
//        transaction.commit();
//        actionMenuId = fragment.customMenu();
//        fragmentParentAction = fragment;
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

    private void verify(){
        MessageBoxDialog alertDialog = MessageBoxDialog.builder(getContext())
                .setTitle("Konfirmasi kedatangan")
                .setMessage("Produk yang dipesan sudah tiba? mohon masukan konfirmasi.")
                .setButton(MessageBoxDialog.BUTTON_OK, "Yakin", view -> {
                    loadingDialog.show();
                    presenter.verify(object.getId());
                }, getActivity().getResources().getColor(R.color.colorError))
                .setButton(MessageBoxDialog.BUTTON_NO, "Tidak", view -> {

                });
        alertDialog.create();
        alertDialog.show();
    }

    private void print(){

    }

    @Override
    public void setPresenter(ProcurementPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onReadyByID(final BaseResponse<Procurement> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                skeleton.hide();
                detailProcurementAdapter.setProducts(data.getData().getDetailProcurementList());
            }
        }, ready?20:300);
    }

    @Override
    public void onVerifyReady(final BaseResponse<Procurement> data) {
        getFragmentManager().beginTransaction()
                .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_FADE)
                .replace(R.id.container, new MasterProcurementFragment())
                .commit();

        loadingDialog.dismiss();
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
        presenter.loadDataByID(object.getId());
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
