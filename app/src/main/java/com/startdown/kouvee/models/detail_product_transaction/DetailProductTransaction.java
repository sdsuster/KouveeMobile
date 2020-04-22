package com.startdown.kouvee.models.detail_product_transaction;

import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.product.Product;
import com.startdown.kouvee.models.product_transaction.ProductTransaction;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductTransaction extends BaseResponse {
    private long totalItem;

    private ProductTransaction productTransaction;

    private Product product;

}
