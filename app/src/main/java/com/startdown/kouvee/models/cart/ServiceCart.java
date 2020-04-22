package com.startdown.kouvee.models.cart;

import com.startdown.kouvee.models.animal.Animal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceCart {
    Long id;

    List<DetailServiceCart> serviceCarts;

    Animal animal;

    String address;

    String telephone;

    String name;

    Date birthDate;



}
