package com.startdown.kouvee.models.cart;

import com.startdown.kouvee.models.product.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailProductCart {
    Long id;

    Long totalItem;

    Product product;
}
