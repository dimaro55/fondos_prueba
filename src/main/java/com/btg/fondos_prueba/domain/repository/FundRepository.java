package com.btg.fondos_prueba.domain.repository;


import com.btg.fondos_prueba.domain.dto.FundDto;

import java.util.List;
import java.util.Optional;

public interface FundRepository {
    List<FundDto> findAll();
    Optional<FundDto> findById(String id);
}
