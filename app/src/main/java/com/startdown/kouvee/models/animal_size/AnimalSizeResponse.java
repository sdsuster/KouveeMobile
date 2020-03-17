package com.startdown.kouvee.models.animal_size;

import com.startdown.kouvee.models.base.BaseResponse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnimalSizeResponse {
    private String name;
}
