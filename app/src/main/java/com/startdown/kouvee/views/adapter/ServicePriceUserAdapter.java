package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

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
import lombok.NonNull;

public class ServicePriceUserAdapter extends RecyclerView.Adapter<ServicePriceUserAdapter.ViewHolder> {
    List<ServicePrice> servicePrices;
    OnAdapterItemClickListener<ServicePriceUserAdapter.ViewHolder, ServicePrice> onAdapterItemClickListener;

    @NonNull
    @Override
    public ServicePriceUserAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.service_price_user_card, parent, false);

        return new ServicePriceUserAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServicePriceUserAdapter.ViewHolder holder, int position) {
        ServicePrice servicePrice = servicePrices.get(position);
        holder.nameTV.setText(servicePrice.getService().getName());
        holder.typeTV.setText(servicePrice.getType().getName()+"-"+servicePrice.getSize().getName());
        holder.priceTV.setText(CurrencyID.format(servicePrice.getPrice()));

        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.typeTV, String.valueOf(position) + "_type");
        ViewCompat.setTransitionName(holder.priceTV, String.valueOf(position) + "_price");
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
