package com.startdown.kouvee.models.animal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalRequest {
    private String username;
    private Integer type;
    private Integer size;
    private String user;
}
