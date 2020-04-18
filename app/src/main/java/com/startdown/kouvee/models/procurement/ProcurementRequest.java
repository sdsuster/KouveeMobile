package com.startdown.kouvee.models.procurement;

import com.startdown.kouvee.models.supplier.Supplier;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProcurementRequest {
    private String noPO;
    private Integer totalProduct;
    private Double total;
    private Integer supplier;
}