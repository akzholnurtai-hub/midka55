package com.akzhol.demo2.mapper;
import com.akzhol.demo2.dto.NationDto;
import com.akzhol.demo2.entity.NationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface NationMapper {
    @Mapping(target = "nameDto", source = "name")
    @Mapping(target = "descriptionDto", source = "description")
    NationDto toDto(NationEntity nationEntity);

    @Mapping(target = "name", source = "nameDto")
    @Mapping(target = "description", source = "descriptionDto")
    NationEntity toEntity(NationDto nationDto);

    List<NationDto> toDtoList(List<NationEntity> nationEntityList);
}
