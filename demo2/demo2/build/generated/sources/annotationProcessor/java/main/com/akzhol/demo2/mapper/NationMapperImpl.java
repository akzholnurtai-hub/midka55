package com.akzhol.demo2.mapper;

import com.akzhol.demo2.dto.NationDto;
import com.akzhol.demo2.entity.NationEntity;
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
public class NationMapperImpl implements NationMapper {

    @Override
    public NationDto toDto(NationEntity nationEntity) {
        if ( nationEntity == null ) {
            return null;
        }

        NationDto nationDto = new NationDto();

        nationDto.setNameDto( nationEntity.getName() );
        nationDto.setDescriptionDto( nationEntity.getDescription() );
        nationDto.setId( nationEntity.getId() );

        return nationDto;
    }

    @Override
    public NationEntity toEntity(NationDto nationDto) {
        if ( nationDto == null ) {
            return null;
        }

        NationEntity nationEntity = new NationEntity();

        nationEntity.setName( nationDto.getNameDto() );
        nationEntity.setDescription( nationDto.getDescriptionDto() );
        nationEntity.setId( nationDto.getId() );

        return nationEntity;
    }

    @Override
    public List<NationDto> toDtoList(List<NationEntity> nationEntityList) {
        if ( nationEntityList == null ) {
            return null;
        }

        List<NationDto> list = new ArrayList<NationDto>( nationEntityList.size() );
        for ( NationEntity nationEntity : nationEntityList ) {
            list.add( toDto( nationEntity ) );
        }

        return list;
    }
}
