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
import com.startdown.kouvee.models.cart.DetailProductCart;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.Formatting;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ProductAddDetailCartAdapter extends RecyclerView.Adapter<ProductAddDetailCartAdapter.ViewHolder> {

    List<DetailProductCart> detailProductCarts;
    OnAdapterItemClickListener<ProductAddDetailCartAdapter.ViewHolder, DetailProductCart> onEditClickListener;
    OnAdapterItemClickListener<ProductAddDetailCartAdapter.ViewHolder, DetailProductCart> onDeleteClickListener;

    public ProductAddDetailCartAdapter(OnAdapterItemClickListener<ProductAddDetailCartAdapter.ViewHolder, DetailProductCart> onEditClickListener,
                                            OnAdapterItemClickListener<ProductAddDetailCartAdapter.ViewHolder, DetailProductCart> onDeleteClickListener){
        this.onEditClickListener = onEditClickListener;
        this.onDeleteClickListener = onDeleteClickListener;
    }

    @NonNull
    @Override
    public ProductAddDetailCartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.detail_add_product_transaction_card, parent, false);

        return new ProductAddDetailCartAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductAddDetailCartAdapter.ViewHolder holder, int position) {
        DetailProductCart detailProductCart = detailProductCarts.get(position);
        holder.nameTV.setText(detailProductCart.getProduct().getName());
        holder.subtotal.setText(String.format("%s", CurrencyID.format(detailProductCart.getProduct().getPrice()*detailProductCart.getTotalItem())));
//        holder.typeTV.setText(servicePrice.getType().getName());

        holder.priceTV.setText(String.format("%s (%d)", CurrencyID.format(detailProductCart.getProduct().getPrice()), detailProductCart.getTotalItem()));

        if (detailProductCart.getProduct().getPhotoUrl() != null && !detailProductCart.getProduct().getPhotoUrl().equalsIgnoreCase("")) {
            Picasso.get().load(Formatting.getServerImgUrl(detailProductCart.getProduct().getPhotoUrl())).into(holder.photoProduct);
        }

        holder.editCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onEditClickListener.onClick(holder, detailProductCart, position);
            }
        });
        holder.deleteCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onDeleteClickListener.onClick(holder, detailProductCart, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return detailProductCarts == null?0: detailProductCarts.size();
    }

    public void setDetailProductCarts(List<DetailProductCart> detailServiceCarts){
        this.detailProductCarts = detailServiceCarts;
        notifyDataSetChanged();
    }


    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.name)
        public TextView nameTV;
        @BindView(R.id.photoProduct)
        public ImageView photoProduct;
        //        @BindView(R.id.sizeTV)
//        public TextView sizeTV;
        @BindView(R.id.subtotal)
        public TextView subtotal;
        @BindView(R.id.price)
        public TextView priceTV;
        @BindView(R.id.edit_cart)
        public MaterialButton editCart;
        @BindView(R.id.delete_cart)
        public MaterialButton deleteCart;
//
//        @BindView(R.id.layout)
//        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}
