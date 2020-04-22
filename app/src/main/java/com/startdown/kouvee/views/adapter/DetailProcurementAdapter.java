package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.procurement.DetailProcurement;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.NonNull;

public class DetailProcurementAdapter extends RecyclerView.Adapter<DetailProcurementAdapter.ViewHolder> {

    List<DetailProcurement> detailProcurementList;
    OnAdapterItemClickListener<DetailProcurementAdapter.ViewHolder, DetailProcurement> onAdapterItemClickListener;

    public DetailProcurementAdapter(OnAdapterItemClickListener<DetailProcurementAdapter.ViewHolder, DetailProcurement> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public DetailProcurementAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.detail_procurement_card, parent, false);

        return new DetailProcurementAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DetailProcurementAdapter.ViewHolder holder, int position) {
        DetailProcurement detailProcurement = detailProcurementList.get(position);
        holder.priceTV.setText(CurrencyID.format(detailProcurement.getProduct().getPrice()) + " ("+String.valueOf(detailProcurement.getTotalItem())+")");
        holder.nameTV.setText(detailProcurement.getProduct().getName());
        holder.subTotalTV.setText("Subtotal : " + CurrencyID.format(detailProcurement.getProduct().getPrice()*detailProcurement.getTotalItem()));
        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.priceTV, String.valueOf(position) + "_price");
        ViewCompat.setTransitionName(holder.subTotalTV, String.valueOf(position) + "_subtotal");
        if (detailProcurement.getProduct().getPhotoUrl() != null && !detailProcurement.getProduct().getPhotoUrl().equalsIgnoreCase("")) {
            Picasso.get().load(Formatting.getServerImgUrl(detailProcurement.getProduct().getPhotoUrl())).into(holder.photoProduct);
        } else {
//            Picasso.get().load(R.drawable.ic_person_outline_black_24dp).into(holder.photoProduct);
        }
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, detailProcurement, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return detailProcurementList == null?0:detailProcurementList.size();
    }

    public void setProducts(List<DetailProcurement> details){
        this.detailProcurementList = details;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.photoProduct)
        public ImageView photoProduct;
        @BindView(R.id.nameTV)
        public TextView nameTV;
        @BindView(R.id.priceTV)
        public TextView priceTV;
        @BindView(R.id.subTotalTV)
        public TextView subTotalTV;
        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}
