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
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class SupplierAdapter extends RecyclerView.Adapter<SupplierAdapter.ViewHolder>{

    List<Supplier> supplierDatas;
    OnAdapterItemClickListener<SupplierAdapter.ViewHolder, Supplier> onAdapterItemClickListener;

    public SupplierAdapter(OnAdapterItemClickListener<SupplierAdapter.ViewHolder, Supplier> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public SupplierAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewSupplier) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.supplier_card, parent, false);

        return new SupplierAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SupplierAdapter.ViewHolder holder, int position) {
        Supplier supplierData = supplierDatas.get(position);
        holder.createdTV.setText(String.format("%s - %s",
                supplierData.getCreatedBy(),
                Formatting.formatDate(supplierData.getCreated())));
        holder.nameTV.setText(supplierData.getName());
        holder.addressTV.setText(supplierData.getAddress());
        holder.telephoneTV.setText(supplierData.getTelephone());
        ViewCompat.setTransitionName(holder.nameTV,String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.addressTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.telephoneTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.createdTV, String.valueOf(position) + "_updated");
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, supplierData, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return supplierDatas == null?0:supplierDatas.size();
    }

    public void setSupplierDatas(List<Supplier> supplierDatas){
        this.supplierDatas = supplierDatas;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.nameTV)
        public TextView nameTV;

        @BindView(R.id.addressTV)
        public TextView addressTV;

        @BindView(R.id.telephoneTV)
        public TextView telephoneTV;

        @BindView(R.id.createdByTV)
        public TextView createdTV;

        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}
