package com.btg.fondos_prueba.domain.service;


import com.btg.fondos_prueba.domain.dto.FundDto;
import com.btg.fondos_prueba.domain.repository.FundRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FundService {
    private final FundRepository fundRepository;

    public FundService(FundRepository fundRepository) {
        this.fundRepository = fundRepository;
    }

    public List<FundDto> findAll(){
        return this.fundRepository.findAll();
    }

    public Optional<FundDto> findById(String id){
        return this.fundRepository.findById(id);
    }
}
