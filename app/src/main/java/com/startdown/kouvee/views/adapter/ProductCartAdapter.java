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
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.service_price.ServicePrice;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ProductCartAdapter extends RecyclerView.Adapter<ProductCartAdapter.ViewHolder> {
    List<Product> products;
    OnAdapterItemClickListener<ProductCartAdapter.ViewHolder, Product> onAdapterItemClickListener;

    public ProductCartAdapter(OnAdapterItemClickListener<ProductCartAdapter.ViewHolder, Product> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ProductCartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.product_cart_card, parent, false);

        return new ProductCartAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductCartAdapter.ViewHolder holder, int position) {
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

        if(product.getStock()<=0){
            holder.addCart.setEnabled(false);
        }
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
        //        @BindView(R.id.sizeTV)
//        public TextView sizeTV;
//        @BindView(R.id.animal_type_size)
//        public TextView animalInfo;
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
