package com.akzhol.demo2.mapper;
import com.akzhol.demo2.dto.CityDto;
import com.akzhol.demo2.entity.CityEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CityMapper {
    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "populationDto", source = "population")
    @Mapping(target = "countryId", source = "country.id")
    CityDto toDto(CityEntity cityEntity);

    @Mapping(target = "name", source = "nameDto")
    @Mapping(target = "population", source = "populationDto")
    @Mapping(target = "country", ignore = true)
    CityEntity toEntity(CityDto cityDto);

    List<CityDto> toDtoList(List<CityEntity> cityEntityList);
}
