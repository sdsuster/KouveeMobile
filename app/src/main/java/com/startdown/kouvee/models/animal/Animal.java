package com.startdown.kouvee.models.animal;

import com.startdown.kouvee.models.animal_size.AnimalSize;
import com.startdown.kouvee.models.animal_type.AnimalType;
import com.startdown.kouvee.models.animalia.Animalia;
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

public class Animal extends Animalia {
    private AnimalType type;
    private AnimalSize size;
    private User user;
    private Date birthDate;
}