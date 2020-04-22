package com.startdown.kouvee.models.transaction;

import lombok.Data;

@Data
public abstract class TransactionRequest{
    private double totalDiscount;

    private double totalPayment;

    private Long member;

}
