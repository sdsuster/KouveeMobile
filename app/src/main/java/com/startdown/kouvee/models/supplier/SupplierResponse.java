package com.startdown.kouvee.models.supplier;

import com.startdown.kouvee.models.base.BaseResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierResponse {
    private String name;
    private String telephone;
    private String address;
    private String createdBy;
    private String updatedBy;
    private String createdDate;
    private String updatedDate;
}
