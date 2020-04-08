package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
public class ServicePriceAdapter extends RecyclerView.Adapter<ServicePriceAdapter.ViewHolder> {
    List<ServicePrice> servicePrices;
    OnAdapterItemClickListener<ServicePriceAdapter.ViewHolder, ServicePrice> onAdapterItemClickListener;

    public ServicePriceAdapter(OnAdapterItemClickListener<ServicePriceAdapter.ViewHolder, ServicePrice> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ServicePriceAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.service_prize_card, parent, false);

        return new ServicePriceAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServicePriceAdapter.ViewHolder holder, int position) {
        ServicePrice servicePrice = servicePrices.get(position);
        holder.nameTV.setText(servicePrice.getService().getName());
        holder.sizeTV.setText(servicePrice.getSize().getName());
        holder.typeTV.setText(servicePrice.getType().getName());
        holder.priceTV.setText(CurrencyID.format(servicePrice.getPrice()));

        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.sizeTV, String.valueOf(position) + "_size");
        ViewCompat.setTransitionName(holder.typeTV, String.valueOf(position) + "_type");
        ViewCompat.setTransitionName(holder.priceTV, String.valueOf(position) + "_price");
        holder.layout.setOnClickListener(new View.OnClickListener() {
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
        @BindView(R.id.sizeTV)
        public TextView sizeTV;
        @BindView(R.id.typeTV)
        public TextView typeTV;
        @BindView(R.id.priceTV)
        public TextView priceTV;

        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}


