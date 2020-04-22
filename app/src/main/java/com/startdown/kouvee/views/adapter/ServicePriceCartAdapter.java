package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ServicePriceCartAdapter extends RecyclerView.Adapter<ServicePriceCartAdapter.ViewHolder> {
    List<ServicePrice> servicePrices;
    OnAdapterItemClickListener<ServicePriceCartAdapter.ViewHolder, ServicePrice> onAdapterItemClickListener;

    public ServicePriceCartAdapter(OnAdapterItemClickListener<ServicePriceCartAdapter.ViewHolder, ServicePrice> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ServicePriceCartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.service_price_cart_card, parent, false);

        return new ServicePriceCartAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServicePriceCartAdapter.ViewHolder holder, int position) {
        ServicePrice servicePrice = servicePrices.get(position);
        holder.nameTV.setText(servicePrice.getService().getName());
        holder.animalInfo.setText(String.format("%s %s", servicePrice.getType().getName(), servicePrice.getSize().getName()));
//        holder.typeTV.setText(servicePrice.getType().getName());
        holder.priceTV.setText(CurrencyID.format(servicePrice.getPrice()));

        holder.addCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, servicePrice, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return servicePrices == null?0: servicePrices.size();
    }

    public void setServicePrices(List<ServicePrice> servicePrices){
        this.servicePrices = servicePrices;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.nameTV)
        public TextView nameTV;
//        @BindView(R.id.sizeTV)
//        public TextView sizeTV;
        @BindView(R.id.animal_type_size)
        public TextView animalInfo;
        @BindView(R.id.priceTV)
        public TextView priceTV;
        @BindView(R.id.add_cart)
        public MaterialButton addCart;
//
//        @BindView(R.id.layout)
//        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}


