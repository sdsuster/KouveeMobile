package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {

    List<Animal> animals;
    OnAdapterItemClickListener<AnimalAdapter.ViewHolder, Animal> onAdapterItemClickListener;

    public AnimalAdapter(OnAdapterItemClickListener<AnimalAdapter.ViewHolder, Animal> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public AnimalAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.animal_card, parent, false);

        return new AnimalAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimalAdapter.ViewHolder holder, int position) {
        Animal animal = animals.get(position);
        holder.sizeTV.setText(animal.getSize().getName());
        holder.typeTV.setText(animal.getType().getName());
//        holder.userTV.setText(animal.getUser().getUsername());
        ViewCompat.setTransitionName(holder.sizeTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.typeTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.userTV, String.valueOf(position) + "_update");
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, animal, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return animals == null?0:animals.size();
    }

    public void setAnimals(List<Animal> animals){
        this.animals = animals;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.sizeTV)
        public TextView sizeTV;
        @BindView(R.id.typeTV)
        public TextView typeTV;
        @BindView(R.id.userTV)
        public  TextView userTV;
        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}
