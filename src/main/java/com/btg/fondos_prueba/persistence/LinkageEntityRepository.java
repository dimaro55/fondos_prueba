package com.btg.fondos_prueba.persistence;

import com.btg.fondos_prueba.domain.dto.LinkageDto;
import com.btg.fondos_prueba.domain.repository.LinkageRepository;
import com.btg.fondos_prueba.persistence.crud.CrudLinkageEntity;
import com.btg.fondos_prueba.persistence.entity.VinculacionMongoEntity;
import com.btg.fondos_prueba.persistence.mapper.LinkageMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class LinkageEntityRepository implements LinkageRepository {

    private final CrudLinkageEntity linkageEntity;
    private final LinkageMapper linkageMapper;

    public LinkageEntityRepository(CrudLinkageEntity linkageEntity, LinkageMapper linkageMapper) {
        this.linkageEntity = linkageEntity;
        this.linkageMapper = linkageMapper;
    }

    @Override
    public List<LinkageDto> findAll() {
        return linkageMapper.toListLinkageDto(linkageEntity.findAll());
    }

    @Override
    public Optional<LinkageDto> findById(String id) {
        return Optional.ofNullable(linkageMapper.toLinkageDto(linkageEntity.findById(id).orElse(null)));
    }

    @Override
    public LinkageDto save(LinkageDto linkageDto) {
        return linkageMapper.toLinkageDto(linkageEntity.save(linkageMapper.toLinkage(linkageDto)));
    }

    @Override
    public LinkageDto upDate(LinkageDto linkageDto) {
        VinculacionMongoEntity existingEntity = linkageEntity.findById(linkageDto.id()).orElse(null);
        if (existingEntity == null) {
            throw new IllegalArgumentException("Vinculacion con id " + linkageDto.id() + " no existe");
        }
        return linkageMapper.toLinkageDto(linkageEntity.save(linkageMapper.toLinkage(linkageDto)));
    }

}
