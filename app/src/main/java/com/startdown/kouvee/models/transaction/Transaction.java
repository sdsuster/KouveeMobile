package com.startdown.kouvee.models.transaction;

import com.startdown.kouvee.models.animal.Animal;
import com.startdown.kouvee.models.base.BaseEntity;
import com.startdown.kouvee.models.base.BaseResponse;
import com.startdown.kouvee.models.user.User;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Transaction extends BaseEntity {
    private double totalDiscount;

    private double totalPayment;

    private String no;

    private String name;

    private String address;

    private User member;

    private String telp;

    private Date birthDate;

    private User cashier;

    private Animal animal;

    private User customerService;

    private double total;

    private Boolean done;
}
