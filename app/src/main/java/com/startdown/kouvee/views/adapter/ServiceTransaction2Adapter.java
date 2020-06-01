package com.startdown.kouvee.views.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.views.fragments.HistoryFragment;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ServiceTransaction2Adapter extends RecyclerView.Adapter<ServiceTransaction2Adapter.ViewHolder> {
    List<ServiceTransaction> serviceTransaction;
    OnAdapterItemClickListener<ServiceTransaction2Adapter.ViewHolder, ServiceTransaction> onAdapterItemClickListener;

    Context context;

    @NonNull
    @Override
    public ServiceTransaction2Adapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.service_transaction_card, parent, false);
        context = parent.getContext();
        return new ServiceTransaction2Adapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceTransaction2Adapter.ViewHolder holder, int position) {
        ServiceTransaction serviceTransaction = this.serviceTransaction.get(position);
        holder.nameTV.setText(serviceTransaction.getNo());
        holder.animalInfo.setText(String.format("%s - %s %s (%s)", serviceTransaction.getAnimal().getName(),
                serviceTransaction.getAnimal().getType().getName(),
                serviceTransaction.getAnimal().getSize().getName(),
                serviceTransaction.getMember() == null ? serviceTransaction.getName() : serviceTransaction.getMember().getName()));
        holder.priceTV.setText(CurrencyID.format(serviceTransaction.getTotal()));
        if(serviceTransaction.getTotalPayment()>serviceTransaction.getTotal()){
            holder.paymentTV.setText("Lunas");
            holder.paymentTV.setBackground(ContextCompat.getDrawable(context, R.drawable.rounded_done_info));
        }else{
            holder.paymentTV.setText("Belum Lunas");
            holder.paymentTV.setBackground(ContextCompat.getDrawable(context, R.drawable.rounded_negative_info));
        }
        if(serviceTransaction.getDone()!=null){
            if(serviceTransaction.getDone()){
                holder.statusTV.setText("Selesai");
                holder.statusTV.setBackground(ContextCompat.getDrawable(context, R.drawable.rounded_done_info));
            }else{
                holder.statusTV.setText("Dalam Proses");
                holder.statusTV.setBackground(ContextCompat.getDrawable(context, R.drawable.rounded_negative_info));
            }
        }else {
            holder.statusTV.setText("Dalam Proses");
            holder.statusTV.setBackground(ContextCompat.getDrawable(context, R.drawable.rounded_negative_info));
        }
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, serviceTransaction, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return serviceTransaction == null?0: serviceTransaction.size();
    }

    public void setServicePrices(List<ServiceTransaction> servicePrices){
        this.serviceTransaction = servicePrices;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.nameTV)
        public TextView nameTV;
        @BindView(R.id.animal_type_size)
        public TextView animalInfo;
        @BindView(R.id.priceTV)
        public TextView priceTV;
        @BindView(R.id.statusTV)
        public TextView statusTV;
        @BindView(R.id.paymentTV)
        public TextView paymentTV;

        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}


