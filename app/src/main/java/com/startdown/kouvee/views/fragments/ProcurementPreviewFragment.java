package com.startdown.kouvee.views.fragments;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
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
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.DownloadTask;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.MessageBoxDialog;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.ProcurementCartActivity;
import com.startdown.kouvee.views.ServiceCartActivity;
import com.startdown.kouvee.views.adapter.DetailProcurementAdapter;

import butterknife.BindView;
import butterknife.ButterKnife;

import static androidx.constraintlayout.widget.Constraints.TAG;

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
    @BindView(R.id.emptyText)
    TextView emptyText;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    boolean ready;
    boolean isRelease = true;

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
        if(object.getNoPO()!=null) {
            noPOTV.setTextColor(getResources().getColor(R.color.colorOnSurface));
            noPOTV.setText(object.getNoPO());
        }else{
            isRelease = false;
            customMenu();
            noPOTV.setTextColor(Color.RED);
            noPOTV.setText("Belum Rilis");
        }
        totalTV.setText(CurrencyID.format(object.getTotal()));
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
        if (isRelease) {
            return R.menu.preview_action_procurement;
        }else{
            return R.menu.preview_action_procurement_before_release;
        }
    }

    @Override
    public void onMenuClick(MenuItem menuItem) {
        switch (menuItem.getItemId()){
            case R.id.action_edit:{
                if(object.getDone()){
                    MessageBoxDialog alertDialog = MessageBoxDialog.builder(getContext())
                            .setTitle("Pesanan Sudah Tiba")
                            .setMessage("Pesanan yang sudah tiba tidak dapat diubah")
                            .setButton(MessageBoxDialog.BUTTON_OK, "Tutup", view -> {

                            }, getActivity().getResources().getColor(R.color.colorError))
                            .setButton(MessageBoxDialog.BUTTON_NO, "Mengerti", view -> {

                            });;
                    alertDialog.create();
                    alertDialog.show();
                    break;
                }else {
                    Intent intent = new Intent(getActivity(), ProcurementCartActivity.class);
                    intent.putExtra("idProcurement",object.getId());
                    startActivityForResult(intent, 1);
                    break;
                }
            }
            case R.id.action_verify:{
                if(object.getDone()){
                    MessageBoxDialog alertDialog = MessageBoxDialog.builder(getContext())
                            .setTitle("Pesanan Sudah Tiba")
                            .setMessage("Pesanan yang sudah tiba tidak dapat diubah")
                            .setButton(MessageBoxDialog.BUTTON_OK, "Tutup", view -> {

                            }, getActivity().getResources().getColor(R.color.colorError))
                            .setButton(MessageBoxDialog.BUTTON_NO, "Mengerti", view -> {

                            });;
                    alertDialog.create();
                    alertDialog.show();
                    break;
                }else {
                    verify();
                }
                break;
            }
            case R.id.action_print:{
                print();
                break;
            }
            case R.id.action_cancel:{
                cancelProcurement();
                break;
            }
            case R.id.action_add:{
                Intent intent = new Intent(getActivity(), ProcurementCartActivity.class);
                intent.putExtra("idProcurement",object.getId());
                startActivityForResult(intent, 1);
                break;
            }
        }
    }

    @Override
    public void onClick(DetailProcurementAdapter.ViewHolder obj, DetailProcurement detailProcurement, int position) {

    }

    private void cancelProcurement(){
        MessageBoxDialog alertDialog = MessageBoxDialog.builder(getContext())
                .setTitle("Pembatalan Pesanan")
                .setMessage("Apakah Anda yakin ingin membatalkan pemesanan?")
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
        new DownloadTask(getContext(), "https://t-science-253809.appspot.com/kouvee/api/report/procurement/detail/"+object.getId());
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
                if(data.getData().getNoPO()!=null) {
                    noPOTV.setTextColor(getResources().getColor(R.color.colorOnSurface));
                    noPOTV.setText(data.getData().getNoPO());
                }else{
                    isRelease = false;
                    customMenu();
                    noPOTV.setTextColor(Color.RED);
                    noPOTV.setText("Belum Rilis");
                }
                emptyText.setVisibility(View.GONE);
                if(data.getData().getDetailProcurementList().size()!=0){
                    detailProcurementAdapter.setProducts(data.getData().getDetailProcurementList());
                }else{
                    emptyText.setVisibility(View.VISIBLE);
                }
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
