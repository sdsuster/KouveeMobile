package com.startdown.kouvee.models.detail_service_transaction;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailServiceTransactionRequest{

    private long totalItem;

    private Long serviceTransaction;

    private Long servicePrice;

}
