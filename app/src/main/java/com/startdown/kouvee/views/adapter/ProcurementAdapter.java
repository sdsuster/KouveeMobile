package com.startdown.kouvee.views.adapter;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.procurement.Procurement;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ProcurementAdapter extends RecyclerView.Adapter<ProcurementAdapter.ViewHolder> {

    List<Procurement> procurements;
    OnAdapterItemClickListener<ProcurementAdapter.ViewHolder, Procurement> onAdapterItemClickListener;

    public ProcurementAdapter(OnAdapterItemClickListener<ProcurementAdapter.ViewHolder, Procurement> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ProcurementAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.procurement_card, parent, false);

        return new ProcurementAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProcurementAdapter.ViewHolder holder, int position) {
        Procurement procurement = procurements.get(position);
        if (procurement.getNoPO()!= null){
            holder.noPOTV.setText(procurement.getNoPO());
        }else{
            holder.noPOTV.setTextColor(Color.RED);
            holder.noPOTV.setText("Belum Rilis");
        }
        holder.totalTV.setText(CurrencyID.format(procurement.getTotal()));
        holder.statusTV.setVisibility(View.GONE);
        if(procurement.getDone()){
            holder.statusTV.setVisibility(View.VISIBLE);
            holder.statusTV.setText("Sudah Tiba");
        }


        holder.supplierTV.setText(procurement.getSupplier().getName());
        ViewCompat.setTransitionName(holder.noPOTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.totalTV, String.valueOf(position) + "_total");
        ViewCompat.setTransitionName(holder.totalProductTV, String.valueOf(position) + "_totalProduct");
        ViewCompat.setTransitionName(holder.supplierTV, String.valueOf(position) + "_supplier");
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, procurement, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return procurements == null?0:procurements.size();
    }

    public void setProcurements(List<Procurement> procurements){
        this.procurements = procurements;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        @BindView(R.id.noPOTV)
        public TextView noPOTV;
        @BindView(R.id.totalTV)
        public TextView totalTV;
        @BindView(R.id.statusTV)
        public TextView statusTV;
        @BindView(R.id.totalProductTV)
        public TextView totalProductTV;
        @BindView(R.id.supplierTV)
        public  TextView supplierTV;
        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}
