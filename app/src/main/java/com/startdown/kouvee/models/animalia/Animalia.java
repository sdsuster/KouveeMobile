package com.startdown.kouvee.models.animalia;

import com.startdown.kouvee.models.base.BaseEntity;

import lombok.Data;

import java.sql.Date;

@Data
public abstract class Animalia extends BaseEntity {
    private String name;
//    private Date birthDate;

}
