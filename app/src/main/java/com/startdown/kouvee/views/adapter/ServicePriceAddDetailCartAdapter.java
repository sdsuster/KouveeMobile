package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.cart.DetailServiceCart;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ServicePriceAddDetailCartAdapter extends RecyclerView.Adapter<ServicePriceAddDetailCartAdapter.ViewHolder> {
    List<DetailServiceCart> detailServiceCarts;
    OnAdapterItemClickListener<ServicePriceAddDetailCartAdapter.ViewHolder, DetailServiceCart> onEditClickListener;
    OnAdapterItemClickListener<ServicePriceAddDetailCartAdapter.ViewHolder, DetailServiceCart> onDeleteClickListener;

    public ServicePriceAddDetailCartAdapter(OnAdapterItemClickListener<ServicePriceAddDetailCartAdapter.ViewHolder, DetailServiceCart> onEditClickListener,
                                            OnAdapterItemClickListener<ServicePriceAddDetailCartAdapter.ViewHolder, DetailServiceCart> onDeleteClickListener){
        this.onEditClickListener = onEditClickListener;
        this.onDeleteClickListener = onDeleteClickListener;
    }

    @NonNull
    @Override
    public ServicePriceAddDetailCartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.detail_add_service_transaction_card, parent, false);

        return new ServicePriceAddDetailCartAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServicePriceAddDetailCartAdapter.ViewHolder holder, int position) {
        DetailServiceCart detailServiceCart = detailServiceCarts.get(position);
        holder.nameTV.setText(detailServiceCart.getServicePrice().getService().getName());
        holder.subtotal.setText(String.format("%s", CurrencyID.format(detailServiceCart.getServicePrice().getPrice()*detailServiceCart.getTotalItem())));
//        holder.typeTV.setText(servicePrice.getType().getName());

        holder.priceTV.setText(String.format("%s (%d)", CurrencyID.format(detailServiceCart.getServicePrice().getPrice()), detailServiceCart.getTotalItem()));

        holder.editCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onEditClickListener.onClick(holder, detailServiceCart, position);
            }
        });
        holder.deleteCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onDeleteClickListener.onClick(holder, detailServiceCart, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return detailServiceCarts == null?0: detailServiceCarts.size();
    }

    public void setDetailServiceCarts(List<DetailServiceCart> detailServiceCarts){
        this.detailServiceCarts = detailServiceCarts;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.name)
        public TextView nameTV;
//        @BindView(R.id.sizeTV)
//        public TextView sizeTV;
        @BindView(R.id.subtotal)
        public TextView subtotal;
        @BindView(R.id.price)
        public TextView priceTV;
        @BindView(R.id.edit_cart)
        public MaterialButton editCart;
        @BindView(R.id.delete_cart)
        public MaterialButton deleteCart;
//
//        @BindView(R.id.layout)
//        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}


