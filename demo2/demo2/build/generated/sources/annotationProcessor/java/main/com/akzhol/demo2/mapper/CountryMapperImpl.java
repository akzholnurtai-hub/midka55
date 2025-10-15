package com.akzhol.demo2.mapper;

import com.akzhol.demo2.dto.CountryDto;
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
public class CountryMapperImpl implements CountryMapper {

    @Override
    public CountryDto toDto(CountryEntity countryEntity) {
        if ( countryEntity == null ) {
            return null;
        }

        CountryDto countryDto = new CountryDto();

        countryDto.setNameDto( countryEntity.getName() );
        countryDto.setPopulationDto( countryEntity.getPopulation() );
        countryDto.setId( countryEntity.getId() );
        countryDto.setContinent( countryEntity.getContinent() );

        return countryDto;
    }

    @Override
    public CountryEntity toEntity(CountryDto countryDto) {
        if ( countryDto == null ) {
            return null;
        }

        CountryEntity countryEntity = new CountryEntity();

        countryEntity.setName( countryDto.getNameDto() );
        countryEntity.setPopulation( countryDto.getPopulationDto() );
        countryEntity.setId( countryDto.getId() );
        countryEntity.setContinent( countryDto.getContinent() );

        return countryEntity;
    }

    @Override
    public List<CountryDto> toDtoList(List<CountryEntity> countryEntityList) {
        if ( countryEntityList == null ) {
            return null;
        }

        List<CountryDto> list = new ArrayList<CountryDto>( countryEntityList.size() );
        for ( CountryEntity countryEntity : countryEntityList ) {
            list.add( toDto( countryEntity ) );
        }

        return list;
    }
}
