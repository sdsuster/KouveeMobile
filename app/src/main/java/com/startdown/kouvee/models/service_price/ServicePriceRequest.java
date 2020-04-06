package com.startdown.kouvee.models.service_price;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServicePriceRequest {
    private Integer type;
    private Integer size;
    private Integer service;
    private String price;
}
