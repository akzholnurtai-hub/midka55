package com.akzhol.demo2.service.impl;


import com.akzhol.demo2.dto.NationDto;
import com.akzhol.demo2.entity.NationEntity;
import com.akzhol.demo2.mapper.NationMapper;
import com.akzhol.demo2.repository.NationRepo;
import com.akzhol.demo2.service.NationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NationServiceImpl implements NationService {
    private final NationMapper nationMapper;
    private final NationRepo nationRepo;

    @Override
    public List<NationDto> getAll(){
        return nationMapper.toDtoList(nationRepo.findAll());
    }

    @Override
    public NationDto getById(Long id) {
        return nationMapper.toDto(nationRepo.findById(id).orElse(null));
    }

    @Override
    public void createNation(NationDto nationDto) {
        nationRepo.save(nationMapper.toEntity(nationDto));
    }

    @Override
    public void updateNation(Long id, NationDto nationDto) {
        NationEntity updateNationEntity = nationRepo.findById(id).orElse(null);

        if (nationDto != null) {
            updateNationEntity.setName(nationDto.getNameDto());
            updateNationEntity.setDescription(nationDto.getDescriptionDto());
        }

        nationRepo.save(updateNationEntity);
    }

    @Override
    public void deleteNation(Long id) {
        nationRepo.deleteById(id);
    }
}
