package com.startdown.kouvee.models.role;

import com.startdown.kouvee.models.base.BaseEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role extends BaseEntity {
    private String name;

    private boolean cashier;

    private boolean customer;

    private boolean customerService;

    private boolean owner;

}
