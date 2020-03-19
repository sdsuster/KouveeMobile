package com.startdown.kouvee.models.supplier;

import com.startdown.kouvee.models.base.BaseEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Supplier extends BaseEntity {
    private String address;
    private String name;
    private String telephone;

}
