package com.akzhol.demo2.service;

import com.akzhol.demo2.dto.NationDto;

import java.util.List;

public interface NationService {
    List<NationDto> getAll();
    NationDto getById(Long id);
    void createNation(NationDto nationDto);
    void updateNation(Long id, NationDto nationDto);
    void deleteNation(Long id);
}
