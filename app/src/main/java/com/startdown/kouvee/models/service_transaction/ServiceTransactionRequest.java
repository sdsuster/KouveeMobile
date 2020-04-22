package com.startdown.kouvee.models.service_transaction;

import com.startdown.kouvee.models.transaction.Transaction;

import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceTransactionRequest extends Transaction {

    private List<Long> detailServiceTransactionList;

}
