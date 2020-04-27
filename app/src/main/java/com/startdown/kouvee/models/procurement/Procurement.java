package com.startdown.kouvee.models.procurement;

import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.supplier.Supplier;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Procurement extends BaseEntity {
    private String noPO;
    private int totalProduct;
    private double total;
    private Boolean done;
    private Supplier supplier;
    private List<DetailProcurement> detailProcurementList;
}