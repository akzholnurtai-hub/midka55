package com.akzhol.demo2.mapper;
import com.akzhol.demo2.dto.CountryDto;
import com.akzhol.demo2.entity.CountryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CountryMapper {

    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "populationDto", source = "population")
    CountryDto toDto(CountryEntity countryEntity);

    @Mapping(target = "name", source = "nameDto")
    @Mapping(target = "population", source = "populationDto")
    CountryEntity toEntity(CountryDto countryDto);

    List<CountryDto> toDtoList(List<CountryEntity> countryEntityList);
}
