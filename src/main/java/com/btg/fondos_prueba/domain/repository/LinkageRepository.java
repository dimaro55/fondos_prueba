package com.btg.fondos_prueba.domain.repository;

import com.btg.fondos_prueba.domain.dto.LinkageDto;

import java.util.List;
import java.util.Optional;

public interface LinkageRepository {
    List<LinkageDto> findAll();
    Optional<LinkageDto> findById(String id);

    LinkageDto save(LinkageDto linkageDto);

    LinkageDto upDate(LinkageDto linkageDto);

}
