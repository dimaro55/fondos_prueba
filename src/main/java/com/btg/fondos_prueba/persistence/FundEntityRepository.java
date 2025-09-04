package com.btg.fondos_prueba.persistence;

import com.btg.fondos_prueba.domain.dto.FundDto;
import com.btg.fondos_prueba.domain.repository.FundRepository;
import com.btg.fondos_prueba.persistence.crud.CrudFundEntity;
import com.btg.fondos_prueba.persistence.mapper.FundMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class FundEntityRepository implements FundRepository {

    private final CrudFundEntity crudFundEntity;
    private final FundMapper fundMapper;

    public FundEntityRepository(CrudFundEntity crudFundEntity, FundMapper fundMapper) {
        this.crudFundEntity = crudFundEntity;
        this.fundMapper = fundMapper;
    }

    @Override
    public List<FundDto> findAll() {
        return fundMapper.toListFundDto(crudFundEntity.findAll());
    }

    @Override
    public Optional<FundDto> findById(String id) {
        return Optional.ofNullable(fundMapper.toFundDto(crudFundEntity.findById(id).orElse(null)));
    }
}
