package com.akzhol.demo2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CityDto {
    private Long id;
    private String nameDto;
    private int populationDto;
    private Long countryId;
}
