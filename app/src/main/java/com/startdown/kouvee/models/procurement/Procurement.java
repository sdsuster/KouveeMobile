package com.startdown.kouvee.models.procurement;

import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animalia.Animalia;
import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.user.User;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Procurement extends BaseEntity {
    private String noPO;
    private int totalProduct;
    private double total;
    private boolean done;
    private Supplier supplier;
}