package com.startdown.kouvee.models.service;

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
public class Service extends BaseEntity {
    private String name;
}
