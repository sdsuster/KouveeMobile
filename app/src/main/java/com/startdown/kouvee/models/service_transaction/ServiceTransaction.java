package com.startdown.kouvee.models.service_transaction;
import com.startdown.kouvee.models.detail_service_transaction.DetailServiceTransaction;
import com.startdown.kouvee.models.transaction.Transaction;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceTransaction extends Transaction implements Serializable {
    private List<DetailServiceTransaction> detailServiceTransactionList;
}
