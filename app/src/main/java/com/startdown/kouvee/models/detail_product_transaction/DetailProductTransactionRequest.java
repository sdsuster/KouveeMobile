package com.startdown.kouvee.models.detail_product_transaction;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductTransactionRequest {
    private long totalItem;

    private Long productTransaction;

    private Long product;
}
