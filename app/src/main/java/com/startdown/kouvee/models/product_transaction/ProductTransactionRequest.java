package com.startdown.kouvee.models.product_transaction;

import com.startdown.kouvee.models.transaction.Transaction;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductTransactionRequest extends Transaction {

    private List<Long> detailProductTransactionList;

}
