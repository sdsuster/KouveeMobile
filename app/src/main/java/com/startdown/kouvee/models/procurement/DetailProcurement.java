package com.startdown.kouvee.models.procurement;

import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.supplier.Supplier;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class DetailProcurement extends BaseEntity {
    private double priceAtTime;
    private Product product;
    private Procurement procurement;
    private int totalItem;
}