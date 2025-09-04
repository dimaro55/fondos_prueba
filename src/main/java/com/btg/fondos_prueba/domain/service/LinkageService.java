package com.btg.fondos_prueba.domain.service;

import com.btg.fondos_prueba.domain.dto.LinkageDto;
import com.btg.fondos_prueba.domain.repository.LinkageRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LinkageService {

    private final LinkageRepository linkageRepository;

    public LinkageService(LinkageRepository linkageRepository) {
        this.linkageRepository = linkageRepository;
    }

    public List<LinkageDto> findAll(){
        return this.linkageRepository.findAll();
    }

    public Optional<LinkageDto> findById(String id){
        return this.linkageRepository.findById(id);
    }

    public LinkageDto save(LinkageDto linkageDto){
        return this.linkageRepository.save(linkageDto);
    }

    public LinkageDto upDate(LinkageDto linkageDto){
        return this.linkageRepository.upDate(linkageDto);
    }


}
