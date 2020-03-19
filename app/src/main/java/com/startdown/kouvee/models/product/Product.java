package com.startdown.kouvee.models.product;

import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.supplier.Supplier;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Product extends BaseEntity {
    private String name;
    private Double price;
    private Integer totalSold;
    private Integer stock;
    private String unit;
    private Integer minimum;
    private String photoUrl;
    private Supplier supplier;
}
