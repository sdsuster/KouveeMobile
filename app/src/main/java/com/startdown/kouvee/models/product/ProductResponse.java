package com.startdown.kouvee.models.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private String name;
    private Double price;
    private Integer totalSold;
    private Integer stock;
    private String unit;
    private Integer minimum;
    private String photoUrl;
}
