package com.startdown.kouvee.views.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.startdown.kouvee.R;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;
import com.startdown.kouvee.models.service_transaction.ServiceTransaction;
import com.startdown.kouvee.utils.CurrencyID;
import com.startdown.kouvee.utils.OnAdapterItemClickListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class ProductTransactionAdapter extends RecyclerView.Adapter<ProductTransactionAdapter.ViewHolder>{
    List<ProductTransaction> productTransaction;
    OnAdapterItemClickListener<ProductTransactionAdapter.ViewHolder, ProductTransaction> onAdapterItemClickListener;

    public ProductTransactionAdapter(OnAdapterItemClickListener<ProductTransactionAdapter.ViewHolder, ProductTransaction> onAdapterItemClickListener){
        this.onAdapterItemClickListener = onAdapterItemClickListener;
    }

    @NonNull
    @Override
    public ProductTransactionAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.product_transaction_card, parent, false);

        return new ProductTransactionAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductTransactionAdapter.ViewHolder holder, int position) {
        ProductTransaction productTransaction = this.productTransaction.get(position);
        holder.nameTV.setText(productTransaction.getNo());
        holder.priceTV.setText(CurrencyID.format(productTransaction.getTotal()));
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onAdapterItemClickListener.onClick(holder, productTransaction, position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return productTransaction == null?0: productTransaction.size();
    }

    public void setServicePrices(List<ProductTransaction> productTransaction){
        this.productTransaction = productTransaction;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        @BindView(R.id.nameTV)
        public TextView nameTV;
        @BindView(R.id.priceTV)
        public TextView priceTV;

        @BindView(R.id.layout)
        public MaterialCardView layout;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }
}
