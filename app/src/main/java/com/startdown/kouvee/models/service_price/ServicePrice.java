package com.startdown.kouvee.models.service_price;

import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.service.Service;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class ServicePrice extends BaseEntity {
    private AnimalType type;
    private AnimalSize size;
    private Service service;
    private Double price;
}
