package com.startdown.kouvee.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.procurement.ProcurementContract;
import com.startdown.kouvee.contracts.service_cart.ServiceCartContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.DetailServiceCart;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.procurement.DetailProcurementRequest;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.presenters.ProcurementPresenter;
import com.startdown.kouvee.presenters.ServiceCartPresenter;
import com.startdown.kouvee.utils.AddToCartDialogAlert;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.MessageBoxDialog;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.OnAddToCart;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.DetailProcurementAdapter;
import com.startdown.kouvee.views.adapter.ProcurementCartAdapter;
import com.startdown.kouvee.views.fragments.MasterProcurementFragment;

import butterknife.BindView;
import butterknife.ButterKnife;

import static androidx.camera.core.CameraX.getContext;

public class ProcurementCartActivity extends AppCompatActivity implements ProcurementContract.View {

    @BindView(R.id.noPO)
    TextView noPO;
    @BindView(R.id.supplierName)
    TextView supplierName;
    @BindView(R.id.total_harga)
    TextView harga;
    @BindView(R.id.add_cart)
    MaterialButton addCart;
    @BindView(R.id.checkout)
    MaterialButton checkout;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    AlertDialog deleteMsgBox;

    Double bufHarga = 0.0;
    Long idProcurement;

    ProcurementCartAdapter detailProcurementAdapter;

    ProcurementContract.Presenter presenter;

    boolean ready;

    AlertDialog loadingDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_procurement_cart);

        ButterKnife.bind(this);

        loadingDialog = ProgressDialogAlert.create(this);
        new ProcurementPresenter(this);
        initView();
    }

    void initView(){
        this.detailProcurementAdapter = new ProcurementCartAdapter(
                new OnAdapterItemClickListener<ProcurementCartAdapter.ViewHolder, DetailProcurement>() {
                    @Override
                    public void onClick(ProcurementCartAdapter.ViewHolder viewHolder, DetailProcurement obj, int position) {
                            AlertDialog editDialog = AddToCartDialogAlert.create(ProcurementCartActivity.this, new OnAddToCart() {
                                @Override
                                public void onAdd(int total) {
                                    loadingDialog.show();
                                    presenter.updateDetail(obj.getId(), DetailProcurementRequest.builder().procurement(idProcurement).product(obj.getId()).totalItem(String.valueOf(total)).build());
                                }
                            }, 999999999, obj.getTotalItem());
                            editDialog.show();
                    }
                },
                new OnAdapterItemClickListener<ProcurementCartAdapter.ViewHolder, DetailProcurement>() {
                    @Override
                    public void onClick(ProcurementCartAdapter.ViewHolder viewHolder, DetailProcurement obj, int position) {
                            MessageBoxDialog
                                    .builder(ProcurementCartActivity.this)
                                    .setButton(MessageBoxDialog.BUTTON_NO, "Tidak",
                                            new View.OnClickListener() {
                                                @Override
                                                public void onClick(View view) {

                                                }
                                            })
                                    .setButton(MessageBoxDialog.BUTTON_OK, "Yakin",
                                            new View.OnClickListener() {
                                                @Override
                                                public void onClick(View view) {
                                                    loadingDialog.show();
                                                    presenter.deleteDetail(obj.getId());
                                                }
                                            })
                                    .setTitle("Menghapus Layanan")
                                    .setMessage("Apakah Anda ingin menghapus daftar transaksi ini?")
                                    .show();
                    }
                }
        );
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(detailProcurementAdapter);
    }

    @Override
    public void onError(String msg) {
        loadingDialog.dismiss();
        final ViewGroup viewGroup = (ViewGroup) ((ViewGroup) this
                .findViewById(android.R.id.content)).getChildAt(0);
        Snackbar.make(viewGroup, msg, BaseTransientBottomBar.LENGTH_LONG)
                .show();
    }

    @Override
    public void setPresenter(ProcurementPresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void onStoreUpdateDetailReady(BaseResponse<DetailProcurement> response) {
        presenter.loadDataByID(getIntent().getLongExtra("idProcurement",0));
        loadingDialog.dismiss();
    }

    @Override
    public void onDeleteDetailReady(BaseResponse<DetailProcurement> response) {
        presenter.loadDataByID(getIntent().getLongExtra("idProcurement",0));
        loadingDialog.dismiss();
    }

    @Override
    public void onReadyByID(final BaseResponse<Procurement> data) {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if(data.getData().getDetailProcurementList().size()!=0) {
                    detailProcurementAdapter.setDetailServiceCarts(data.getData().getDetailProcurementList());
                    recyclerView.setAdapter(detailProcurementAdapter);
                }
                else{
                    detailProcurementAdapter.setDetailServiceCarts(null);
                    recyclerView.setAdapter(detailProcurementAdapter);
                }
            }
        }, ready?20:300);
        bufHarga = 0.0;
        for (DetailProcurement d:
                data.getData().getDetailProcurementList()
        ) {
            bufHarga+=d.getTotalItem() * d.getProduct().getPrice();
        }
        supplierName.setText(data.getData().getSupplier().getName());
        if(data.getData().getNoPO()!=null) {
            noPO.setText(data.getData().getNoPO());
        }else{
            noPO.setTextColor(Color.RED);
            noPO.setText("Belum Rilis");
        }
        harga.setText(CurrencyID.format(bufHarga));
        loadingDialog.dismiss();
        checkout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadingDialog.show();
                presenter.confirm(data.getData().getId());
            }
        });
        idProcurement = data.getData().getId();
        addCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProcurementCartActivity.this, AddProcurementCartActivity.class);
                intent.putExtra(AddProcurementCartActivity.ARG_SUPPLIERID, data.getData().getSupplier().getId());
                intent.putExtra(AddProcurementCartActivity.ARG_PROCUREMENTID, data.getData().getId());
                startActivity(intent);
            }
        });
        if (data.getData().getDetailProcurementList().size() > 0){
            if(data.getData().getNoPO()==null) {
                checkout.setEnabled(true);
            }else {
                checkout.setEnabled(false);
            }
        }else {
            checkout.setEnabled(false);
        }
        if(data.getData().getNoPO()!=null){
            addCart.setEnabled(false);
        }else {
            addCart.setEnabled(true);
        }
    }

    @Override
    public void onVerifyReady(final BaseResponse<Procurement> data) {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("KKKT", true);
        setResult(1, resultIntent);
        finish();
        loadingDialog.dismiss();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadingDialog.show();
        Log.d("id proc: ",String.valueOf(getIntent().getLongExtra("idProcurement",0)));
        presenter.loadDataByID(getIntent().getLongExtra("idProcurement",0));
    }
}
