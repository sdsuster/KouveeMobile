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
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class AnimalTypeAdapter extends RecyclerView.Adapter<AnimalTypeAdapter.ViewHolder>{

    List<AnimalType> animalTypes;
    OnAdapterItemClickListener<AnimalTypeAdapter.ViewHolder, AnimalType> onAdapterItemClickListener;

    public AnimalTypeAdapter(OnAdapterItemClickListener<AnimalTypeAdapter.ViewHolder, AnimalType> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public AnimalTypeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.animal_type_card, parent, false);

        return new AnimalTypeAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalTypeAdapter.ViewHolder holder, int position) {
        AnimalType animalType = animalTypes.get(position);
        holder.createdTV.setText(String.format("%s - %s",
                animalType.getCreatedBy(),
                Formatting.formatDate(animalType.getCreated())));
        holder.nameTV.setText(animalType.getName());
        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.createdTV, String.valueOf(position) + "_updated");
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, animalType, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return animalTypes == null?0:animalTypes.size();
    }

    public void setAnimalTypes(List<AnimalType> animalTypes){
        this.animalTypes = animalTypes;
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
