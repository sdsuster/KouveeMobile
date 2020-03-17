package com.startdown.kouvee.models.animal_type;

import com.startdown.kouvee.models.base.BaseEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor


public class AnimalType extends BaseEntity {
    private String name;
}