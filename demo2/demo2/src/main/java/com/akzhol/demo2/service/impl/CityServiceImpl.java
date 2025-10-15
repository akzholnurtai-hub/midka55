package com.akzhol.demo2.service.impl;

import com.akzhol.demo2.dto.CityDto;
import com.akzhol.demo2.entity.CityEntity;
import com.akzhol.demo2.entity.CountryEntity;
import com.akzhol.demo2.mapper.CityMapper;
import com.akzhol.demo2.repository.CityRepo;
import com.akzhol.demo2.repository.CountryRepo;
import com.akzhol.demo2.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {
    private final CityMapper cityMapper;
    private final CityRepo cityRepo;
    private final CountryRepo countryRepo;

    @Override
    public List<CityDto> getAll() {
        return cityMapper.toDtoList(cityRepo.findAll());
    }

    @Override
    public CityDto getById(Long id) {
        return cityMapper.toDto(cityRepo.findById(id).orElse(null));
    }

    @Override
    public void createCity(CityDto cityDto) {
        CityEntity cityEntity = cityMapper.toEntity(cityDto);

        CountryEntity country = countryRepo.findById(cityDto.getCountryId()).orElse(null);
        cityEntity.setCountry(country);

        cityRepo.save(cityMapper.toEntity(cityDto));
    }

    @Override
    public void updateCity(Long id, CityDto cityDto) {
        CityEntity updateCityEntity = cityRepo.findById(id).orElse(null);

        if(cityDto != null){
            updateCityEntity.setName(cityDto.getNameDto());
            updateCityEntity.setPopulation(cityDto.getPopulationDto());

            CountryEntity country = countryRepo.findById(cityDto.getCountryId()).orElse(null);
            updateCityEntity.setCountry(country);
        }

        cityRepo.save(updateCityEntity);
    }

    @Override
    public void deleteCity(Long id) {
        cityRepo.deleteById(id);
    }
}
