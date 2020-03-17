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
import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class AnimalSizeAdapter extends RecyclerView.Adapter<AnimalSizeAdapter.ViewHolder> {

    List<AnimalSize> animalSizes;
    OnAdapterItemClickListener<ViewHolder, AnimalSize> onAdapterItemClickListener;

    public AnimalSizeAdapter(OnAdapterItemClickListener<ViewHolder, AnimalSize> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.animal_size_card, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AnimalSize animalSize = animalSizes.get(position);
        holder.createdTV.setText(String.format("%s - %s",
                animalSize.getCreatedBy(),
                Formatting.formatDate(animalSize.getCreated())));
        holder.nameTV.setText(animalSize.getName());
        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.createdTV, String.valueOf(position) + "_updated");
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, animalSize, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return animalSizes == null?0:animalSizes.size();
    }

    public void setAnimalSizes(List<AnimalSize> animalSizes){
        this.animalSizes = animalSizes;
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
