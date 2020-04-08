package com.startdown.kouvee.views.adapter;

import android.util.Log;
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
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.user.User;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;
import com.startdown.kouvee.utils.Session;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    List<Product> products;
    OnAdapterItemClickListener<ProductAdapter.ViewHolder, Product> onAdapterItemClickListener;

    public ProductAdapter(OnAdapterItemClickListener<ProductAdapter.ViewHolder, Product> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ProductAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.product_card, parent, false);

        return new ProductAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductAdapter.ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.priceTV.setText(CurrencyID.format(product.getPrice()));
        holder.nameTV.setText(product.getName());
        holder.stockTV.setText("Stock : " + String.valueOf(product.getStock()));
        holder.supplierTV.setText(product.getSupplier().getName());
        ViewCompat.setTransitionName(holder.nameTV, String.valueOf(position) + "_text");
        ViewCompat.setTransitionName(holder.priceTV, String.valueOf(position) + "_price");
        ViewCompat.setTransitionName(holder.stockTV, String.valueOf(position) + "_stock");
        ViewCompat.setTransitionName(holder.supplierTV, String.valueOf(position) + "_supplier");
        if (product.getPhotoUrl() != null && !product.getPhotoUrl().equalsIgnoreCase("")) {
            Picasso.get().load(Formatting.getServerImgUrl(product.getPhotoUrl())).into(holder.photoProduct);
        } else {
//            Picasso.get().load(R.drawable.ic_person_outline_black_24dp).into(holder.photoProduct);
        }
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, product, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return products == null?0:products.size();
    }

    public void setProducts(List<Product> products){
        this.products = products;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.photoProduct)
        public ImageView photoProduct;
        @BindView(R.id.nameTV)
        public TextView nameTV;
        @BindView(R.id.priceTV)
        public TextView priceTV;
        @BindView(R.id.stockTV)
        public TextView stockTV;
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
