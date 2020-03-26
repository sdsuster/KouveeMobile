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
import com.startdown.kouvee.models.service.Service;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.views.fragments.MasterServiceFragment;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ViewHolder> {
    List<Service> services;
    OnAdapterItemClickListener<ServiceAdapter.ViewHolder, Service> onAdapterItemClickListener;

    public ServiceAdapter(MasterServiceFragment onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ServiceAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.service_card, parent, false);

        return new ServiceAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Service service = services.get(position);
        holder.createdTV.setText(String.format("%s - %s",
                service.getCreatedBy(),
                Formatting.formatDate(service.getCreated())));
        holder.nameTV.setText(service.getName());
        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.createdTV, String.valueOf(position) + "_updated");
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, service, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return services == null?0:services.size();
    }

    public void setServices(List<Service> services){
        this.services = services;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.nameTV)
        public TextView nameTV;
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


