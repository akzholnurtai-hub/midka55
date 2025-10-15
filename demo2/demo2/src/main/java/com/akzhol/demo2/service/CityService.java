package com.akzhol.demo2.service;

import com.akzhol.demo2.dto.CityDto;

import java.util.List;

public interface CityService {
    List<CityDto> getAll();
    CityDto getById(Long id);
    void createCity(CityDto cityDto);
    void updateCity(Long id, CityDto cityDto);
    void deleteCity(Long id);
}
