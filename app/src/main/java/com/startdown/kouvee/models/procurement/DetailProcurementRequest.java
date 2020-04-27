package com.startdown.kouvee.models.procurement;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class DetailProcurementRequest {
    private Long procurement;
    private Long product;
    private String totalItem;
}