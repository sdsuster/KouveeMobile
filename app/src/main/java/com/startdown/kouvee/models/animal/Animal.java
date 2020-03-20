package com.startdown.kouvee.models.animal;

import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.supplier.Supplier;
import com.startdown.kouvee.models.user.User;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Animal extends BaseEntity {
    private String username;
    private AnimalType type;
    private AnimalSize size;
    private User user;
}
