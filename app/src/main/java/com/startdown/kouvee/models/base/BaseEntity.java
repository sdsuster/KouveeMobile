package com.startdown.kouvee.models.base;

import java.io.Serializable;
import java.util.Date;

import lombok.Data;

@Data
public class BaseEntity implements Serializable {

    private Long id;

    private Date created;

    private String createdBy;

    private Date updated;

    private String updatedBy;
}
