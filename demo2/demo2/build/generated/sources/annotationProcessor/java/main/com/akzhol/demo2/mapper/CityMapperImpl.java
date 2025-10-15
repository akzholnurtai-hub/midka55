package com.akzhol.demo2.mapper;

import com.akzhol.demo2.dto.CityDto;
import com.akzhol.demo2.entity.CityEntity;
import com.akzhol.demo2.entity.CountryEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-15T13:12:36+0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 17.0.16 (Microsoft)"
)
@Component
public class CityMapperImpl implements CityMapper {

    @Override
    public CityDto toDto(CityEntity cityEntity) {
        if ( cityEntity == null ) {
            return null;
        }

        CityDto cityDto = new CityDto();

        cityDto.setNameDto( cityEntity.getName() );
        cityDto.setPopulationDto( cityEntity.getPopulation() );
        cityDto.setCountryId( cityEntityCountryId( cityEntity ) );
        cityDto.setId( cityEntity.getId() );

        return cityDto;
    }

    @Override
    public CityEntity toEntity(CityDto cityDto) {
        if ( cityDto == null ) {
            return null;
        }

        CityEntity cityEntity = new CityEntity();

        cityEntity.setName( cityDto.getNameDto() );
        cityEntity.setPopulation( cityDto.getPopulationDto() );
        cityEntity.setId( cityDto.getId() );

        return cityEntity;
    }

    @Override
    public List<CityDto> toDtoList(List<CityEntity> cityEntityList) {
        if ( cityEntityList == null ) {
            return null;
        }

        List<CityDto> list = new ArrayList<CityDto>( cityEntityList.size() );
        for ( CityEntity cityEntity : cityEntityList ) {
            list.add( toDto( cityEntity ) );
        }

        return list;
    }

    private Long cityEntityCountryId(CityEntity cityEntity) {
        if ( cityEntity == null ) {
            return null;
        }
        CountryEntity country = cityEntity.getCountry();
        if ( country == null ) {
            return null;
        }
        Long id = country.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
