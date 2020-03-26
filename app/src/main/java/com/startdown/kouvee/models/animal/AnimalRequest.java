package com.startdown.kouvee.models.animal;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalRequest {
    private Integer type;
    private Integer size;
    private Integer user;
    private String name;
    private String birthDate;
}