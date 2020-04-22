package com.startdown.kouvee.views;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.service_cart.ServiceCartContract;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.cart.DetailServiceCart;
import com.startdown.kouvee.models.cart.ServiceCart;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.presenters.ServiceCartPresenter;
import com.startdown.kouvee.utils.AddToCartDialogAlert;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.MessageBoxDialog;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.OnAddToCart;
import com.startdown.kouvee.utils.ProgressDialogAlert;
import com.startdown.kouvee.views.adapter.ServicePriceAddDetailCartAdapter;

import org.w3c.dom.Text;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ServiceCartActivity extends AppCompatActivity implements ServiceCartContract.View {

    @BindView(R.id.name)
    TextView name;
    @BindView(R.id.animal_type_size)
    TextView animalInfo;
    @BindView(R.id.total_harga)
    TextView harga;
    @BindView(R.id.add_cart)
    MaterialButton addCart;
    @BindView(R.id.checkout)
    MaterialButton checkout;
    @BindView(R.id.recyclerView)
    RecyclerView recyclerView;

    AlertDialog deleteMsgBox;

    ServiceCartContract.Presenter presenter;

    AlertDialog loadingDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_cart);

        ButterKnife.bind(this);

        loadingDialog = ProgressDialogAlert.create(this);
        new ServiceCartPresenter(this);
        initView();
    }

    void initView(){
    }

    @Override
    public void onReady(BaseResponse<ServiceCart> data) {
        Double bufHarga = 0.0;
        ServiceCart serviceCart = data.getData();
        Animal animal = serviceCart.getAnimal();
        User user = serviceCart.getAnimal().getUser();
        name.setText(user == null ? serviceCart.getName() : user.getName());
        animalInfo.setText(String.format("%s - %s %s",
                animal.getName(),
                animal.getType().getName(),
                animal.getSize().getName())
        );
        ServicePriceAddDetailCartAdapter servicePriceAddDetailCartAdapter = new ServicePriceAddDetailCartAdapter(
                new OnAdapterItemClickListener<ServicePriceAddDetailCartAdapter.ViewHolder, DetailServiceCart>() {
                    @Override
                    public void onClick(ServicePriceAddDetailCartAdapter.ViewHolder viewHolder, DetailServiceCart obj, int position) {
                        AlertDialog editDialog = AddToCartDialogAlert.create(ServiceCartActivity.this, new OnAddToCart() {
                            @Override
                            public void onAdd(int total) {
                                loadingDialog.show();
                                presenter.update(obj.getServicePrice().getId(), total);
                            }
                        }, 999999999, obj.getTotalItem().intValue());
                        editDialog.show();
                    }
                },
                new OnAdapterItemClickListener<ServicePriceAddDetailCartAdapter.ViewHolder, DetailServiceCart>() {
                    @Override
                    public void onClick(ServicePriceAddDetailCartAdapter.ViewHolder viewHolder, DetailServiceCart obj, int position) {
                        MessageBoxDialog
                            .builder(ServiceCartActivity.this)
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
                                            presenter.delete(obj.getServicePrice().getId());
                                        }
                                    })
                        .setTitle("Menghapus Layanan")
                        .setMessage("Apakah Anda ingin menghapus daftar transaksi ini?")
                        .show();
                    }
                }
        );
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        servicePriceAddDetailCartAdapter.setDetailServiceCarts(serviceCart.getServiceCarts());

        recyclerView.setAdapter(servicePriceAddDetailCartAdapter);
        for (DetailServiceCart d:
                serviceCart.getServiceCarts()
             ) {
            bufHarga+=d.getTotalItem() * d.getServicePrice().getPrice();
        }
        harga.setText(CurrencyID.format(bufHarga));
        loadingDialog.dismiss();
        checkout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                loadingDialog.show();
                presenter.checkout();
            }
        });
        addCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ServiceCartActivity.this, AddServiceCartActivity.class);
                intent.putExtra(AddServiceCartActivity.ARG_ANIMALID, animal.getId());
                startActivity(intent);
            }
        });
        if (serviceCart.getServiceCarts().size() > 0){
            checkout.setEnabled(true);
        }else {
            checkout.setEnabled(false);
        }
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
    public void onDeleteReady(BaseResponse<ServiceCart> response) {
        onReady(response);
    }

    @Override
    public void onStoreUpdateReady(BaseResponse<ServiceCart> response) {
        onReady(response);
    }

    @Override
    public void setPresenter(ServiceCartContract.Presenter presenter) {
        this.presenter = presenter;
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadingDialog.show();
        presenter.loadData();
    }
    @Override
    public void onCheckoutSuccess() {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("KKKT", true);
        setResult(1, resultIntent);
        finish();
    }
}
