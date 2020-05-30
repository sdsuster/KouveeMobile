package com.startdown.kouvee.views.fragments;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.startdown.kouvee.R;
import com.startdown.kouvee.contracts.service_price.ServicePriceContract;
import com.startdown.kouvee.contracts.service_transaction.ServiceTransactionContract;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.detail_service_transaction.DetailServiceTransaction;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.presenters.ServicePricePresenter;
import com.startdown.kouvee.presenters.ServiceTransactionPresenter;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.MessageBoxDialog;
import com.startdown.kouvee.utils.ParentActionHandler;
import com.startdown.kouvee.utils.ProgressDialogAlert;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ServiceTransactionPreviewFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ServiceTransactionPreviewFragment extends Fragment implements ParentActionHandler, ServiceTransactionContract.View{
    private ServiceTransaction object;
    @BindView(R.id.no)
    TextView no;
    @BindView(R.id.name)
    TextView nameTV;
    @BindView(R.id.animal_type_size)
    TextView animalTypeSize;
    @BindView(R.id.address)
    TextView address;
    @BindView(R.id.telp)
    TextView telp;
    @BindView(R.id.createdByTV)
    TextView createdByTV;
    @BindView(R.id.animal_name)
    TextView animalName;
    @BindView(R.id.detail_item)
    LinearLayout detailView;
    @BindView(R.id.total_harga)
    TextView totalPrice;
    @BindView(R.id.cs_name)
    TextView csName;
    @BindView(R.id.cashier_name)
    TextView cashierName;
    @BindView(R.id.status)
    TextView status;
    @BindView(R.id.done)
    TextView done;




    public static final String ARG_PARAM1 = "object";

    AlertDialog loadingDialog;

    ServiceTransactionPresenter presenter;

    public ServiceTransactionPreviewFragment() {
        // Required empty public constructor
        new ServiceTransactionPresenter(this);
    }

    public static ServiceTransactionPreviewFragment newInstance(ServiceTransaction serviceTransaction) {
      ServiceTransactionPreviewFragment fragment = new ServiceTransactionPreviewFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM1, serviceTransaction);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            object = (ServiceTransaction) getArguments().getSerializable(ARG_PARAM1);
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);
        initView();
    }

    @SuppressLint("DefaultLocale")
    private void initView(){
        if(object.getMember() == null){
            nameTV.setText(object.getName());
            address.setText(object.getAddress());
            telp.setText(object.getAddress());

        }else {
            nameTV.setText(object.getMember().getName());
            address.setText(object.getMember().getAddress());
            telp.setText(object.getMember().getAddress());

        }
        no.setText(object.getNo());
        animalName.setText(object.getAnimal().getName());
        animalTypeSize.setText(String.format("%s (%s)", object.getAnimal().getType().getName(), object.getAnimal().getSize().getName()));
        createdByTV.setText(String.format("%s - %s", object.getCreatedBy(), Formatting.formatDate(object.getCreated())));
//        updatedByTV.setText(String.format("%s - %s", object.getUpdatedBy(), Formatting.formatDate(object.getUpdated())));
        loadingDialog = ProgressDialogAlert.create(getActivity());
        totalPrice.setText(CurrencyID.format(object.getTotal()));
        csName.setText(object.getCustomerService().getName());
        cashierName.setText(object.getCashier() == null ? "-":object.getCashier().getName());
        if(object.getDone()!=null){
            done.setText(object.getDone()==true?"Selesai":"Belum selesai");
        }else{
            done.setText("Belum Selesai");
        }
        status.setText(object.getTotalPayment()==0?"Belum Lunas":"Lunas");
        for (DetailServiceTransaction dpt:
                object.getDetailServiceTransactionList()) {
            View child = getLayoutInflater().inflate(R.layout.detail_service_transaction_card, null);

            TextView name = child.findViewById(R.id.name);
            TextView price = child.findViewById(R.id.price);
            TextView subtotal = child.findViewById(R.id.subtotal);

            name.setText(dpt.getServicePrice().getService().getName());
            price.setText(String.format("%s (%d)", CurrencyID.format(dpt.getServicePrice().getPrice()), dpt.getTotalItem()));
            subtotal.setText(CurrencyID.format(dpt.getServicePrice().getPrice()* dpt.getTotalItem()));



            ViewGroup.MarginLayoutParams p = (ViewGroup.MarginLayoutParams) new ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            p.setMargins(0, 0, 0, 8);
           child.setLayoutParams(p);
            detailView.addView(child);
        }
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_service_transaction_preview, container, false);
    }

    @Override
    public int customMenu() {
        return R.menu.preview_action_service_transaction;
    }

    @Override
    public void onMenuClick(MenuItem menuItem) {
        switch (menuItem.getItemId()){
            case R.id.action_verify:{
                done();
                break;
            }
        }
    }

    private void edit(){
//        getFragmentManager().beginTransaction()
//                .setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_left,
//                        R.anim.slide_out_right, R.anim.slide_in_right)
//                .replace(R.id.container, ServicePriceFormFragment.newInstance(object, this))
//                .addToBackStack(null)
//                .commit();


        BottomAppBar appBar = getActivity().findViewById(R.id.bar);
        appBar.getMenu().clear();
    }

    private void done(){
        MessageBoxDialog alertDialog = MessageBoxDialog.builder(getContext())
                .setTitle("Status pengerjaan")
                .setMessage("Apakah Anda yakin jasa layanan telah selesai?")
                .setButton(MessageBoxDialog.BUTTON_OK, "Yakin", view -> {
                    loadingDialog.show();
                    presenter.done(object.getId());
//                    presenter.delete(object.getId());
                }, getActivity().getResources().getColor(R.color.colorError))
                .setButton(MessageBoxDialog.BUTTON_NO, "Tidak", view -> {

                });
        alertDialog.create();
        alertDialog.show();
    }

    @Override
    public void setPresenter(ServiceTransactionPresenter presenter) {
        this.presenter = presenter;
    }

//    @Override
//    public void onStoreUpdateReady(BaseResponse<ServicePrice> response) {
////        this.object = response.getData();
//        initView();
//    }

//    @Override
//    public void onDeleteReady(BaseResponse<ServicePrice> response) {
//        loadingDialog.dismiss();
//        getFragmentManager().popBackStack();
//    }

    @Override
    public void onDoneReady(String msg) {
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
        if(customMenu()!=0){
            appBar.replaceMenu(customMenu());
        }else{
            appBar.getMenu().clear();
        }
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


