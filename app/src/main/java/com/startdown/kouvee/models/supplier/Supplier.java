package com.startdown.kouvee.models.supplier;

import com.startdown.kouvee.models.base.BaseEntity;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Supplier extends BaseEntity {
    private String name;
    private String address;
    private String telephone;

}
