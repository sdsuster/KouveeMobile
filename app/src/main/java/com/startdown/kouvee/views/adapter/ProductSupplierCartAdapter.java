package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.squareup.picasso.Picasso;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import lombok.NonNull;

public class ProductSupplierCartAdapter extends RecyclerView.Adapter<ProductSupplierCartAdapter.ViewHolder> {
    List<Product> products;
    OnAdapterItemClickListener<ProductSupplierCartAdapter.ViewHolder, Product> onAdapterItemClickListener;

    public ProductSupplierCartAdapter(OnAdapterItemClickListener<ViewHolder, Product> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ProductSupplierCartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.procurement_add_cart_card, parent, false);

        return new ProductSupplierCartAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductSupplierCartAdapter.ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.nameTV.setText(product.getName());
        holder.priceTV.setText(CurrencyID.format(product.getPrice()));
        if (product.getPhotoUrl() != null && !product.getPhotoUrl().equalsIgnoreCase("")) {
            Picasso.get().load(Formatting.getServerImgUrl(product.getPhotoUrl())).into(holder.photoProduct);
        }
        holder.addCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, product, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return products == null?0: products.size();
    }

    public void setServicePrices(List<Product> products){
        this.products = products;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.nameTV)
        public TextView nameTV;
        @BindView(R.id.priceTV)
        public TextView priceTV;
        @BindView(R.id.add_cart)
        public MaterialButton addCart;
        @BindView(R.id.photoProduct)
        public ImageView photoProduct;
//
//        @BindView(R.id.layout)
//        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}