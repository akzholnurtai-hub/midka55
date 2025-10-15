package com.akzhol.demo2.service.impl;

import com.akzhol.demo2.dto.CountryDto;
import com.akzhol.demo2.entity.CountryEntity;
import com.akzhol.demo2.mapper.CountryMapper;
import com.akzhol.demo2.repository.CountryRepo;
import com.akzhol.demo2.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryMapper countryMapper;
    private final CountryRepo countryRepo;

    @Override
    public List<CountryDto> getAll() {
        return countryMapper.toDtoList(countryRepo.findAll());
    }

    @Override
    public CountryDto getById(Long id) {
        return countryMapper.toDto(countryRepo.findById(id).orElse(null));
    }

    @Override
    public void createCountry(CountryDto countryDto) {
        countryRepo.save(countryMapper.toEntity(countryDto));
    }

    @Override
    public void updateCountry(Long id, CountryDto countryDto) {
        CountryEntity updateCountryEntity = countryRepo.findById(id).orElse(null);

        if(countryDto != null){
            updateCountryEntity.setName(countryDto.getNameDto());
            updateCountryEntity.setPopulation(countryDto.getPopulationDto());
            updateCountryEntity.setContinent(countryDto.getContinent());
        }

        countryRepo.save(updateCountryEntity);
    }

    @Override
    public void deleteCountry(Long id) {
        countryRepo.deleteById(id);
    }
}
