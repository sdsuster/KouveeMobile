package com.startdown.kouvee.models.product_transaction;

import com.startdown.kouvee.models.detail_product_transaction.DetailProductTransaction;
import com.startdown.kouvee.models.transaction.Transaction;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductTransaction extends Transaction {

    private List<DetailProductTransaction> detailProductTransactionList;
}
