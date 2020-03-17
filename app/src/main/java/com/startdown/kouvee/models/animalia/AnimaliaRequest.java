package com.startdown.kouvee.models.animalia;

import lombok.Data;

import java.sql.Date;

@Data
public abstract class AnimaliaRequest {
    private Long type;
    private Long size;
    private Long user;
}
