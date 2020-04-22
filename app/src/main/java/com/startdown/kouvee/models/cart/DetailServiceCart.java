package com.startdown.kouvee.models.cart;

import com.startdown.kouvee.models.service_price.ServicePrice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailServiceCart {
    Long id;

    Long totalItem;

    ServicePrice servicePrice;
}
