package com.startdown.kouvee.models.detail_service_transaction;


import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.service_price.ServicePrice;

import lombok.Data;

@Data
public class DetailServiceTransaction extends BaseEntity {
    private long totalItem;

    private ServicePrice servicePrice;
}
