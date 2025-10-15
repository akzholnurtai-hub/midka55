package com.akzhol.demo2.service;

import com.akzhol.demo2.dto.CountryDto;

import java.util.List;

public interface CountryService {
    List<CountryDto> getAll();
    CountryDto getById(Long id);
    void createCountry(CountryDto countryDto);
    void updateCountry(Long id, CountryDto countryDto);
    void deleteCountry(Long id);
}
