package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.cart.DetailServiceCart;
import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ProcurementCartAdapter extends RecyclerView.Adapter<ProcurementCartAdapter.ViewHolder> {
    List<DetailProcurement> procurementCarts;
    OnAdapterItemClickListener<ProcurementCartAdapter.ViewHolder, DetailProcurement> onEditClickListener;
    OnAdapterItemClickListener<ProcurementCartAdapter.ViewHolder, DetailProcurement> onDeleteClickListener;

    public ProcurementCartAdapter(OnAdapterItemClickListener<ProcurementCartAdapter.ViewHolder, DetailProcurement> onEditClickListener,
                                            OnAdapterItemClickListener<ProcurementCartAdapter.ViewHolder, DetailProcurement> onDeleteClickListener){
        this.onEditClickListener = onEditClickListener;
        this.onDeleteClickListener = onDeleteClickListener;
    }

    @NonNull
    @Override
    public ProcurementCartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.detail_add_product_transaction_card, parent, false);

        return new ProcurementCartAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProcurementCartAdapter.ViewHolder holder, int position) {
        DetailProcurement detailServiceCart = procurementCarts.get(position);
        holder.nameTV.setText(detailServiceCart.getProduct().getName());
        holder.subtotal.setText(String.format("%s", CurrencyID.format(detailServiceCart.getProduct().getPrice()*detailServiceCart.getTotalItem())));
//        holder.typeTV.setText(servicePrice.getType().getName());

        holder.priceTV.setText(String.format("%s (%d)", CurrencyID.format(detailServiceCart.getProduct().getPrice()), detailServiceCart.getTotalItem()));

        if (detailServiceCart.getProduct().getPhotoUrl() != null && !detailServiceCart.getProduct().getPhotoUrl().equalsIgnoreCase("")) {
            Picasso.get().load(Formatting.getServerImgUrl(detailServiceCart.getProduct().getPhotoUrl())).into(holder.photoProduct);
        }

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

        if(detailServiceCart.getProcurement().getNoPO()!= null){
            holder.deleteCart.setEnabled(false);
            holder.editCart.setEnabled(false);
        }

    }


    @Override
    public int getItemCount() {
        return procurementCarts == null?0: procurementCarts.size();
    }

    public void setDetailServiceCarts(List<DetailProcurement> detailServiceCarts){
        this.procurementCarts = detailServiceCarts;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.name)
        public TextView nameTV;
        @BindView(R.id.photoProduct)
        public ImageView photoProduct;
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


