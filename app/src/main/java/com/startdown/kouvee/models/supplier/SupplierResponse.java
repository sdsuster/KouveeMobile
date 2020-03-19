package com.startdown.kouvee.models.supplier;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class SupplierResponse {
    private String name;
    private String address;
    private String telephone;
}
