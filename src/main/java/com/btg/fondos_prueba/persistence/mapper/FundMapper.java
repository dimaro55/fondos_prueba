package com.btg.fondos_prueba.persistence.mapper;


import com.btg.fondos_prueba.domain.dto.FundDto;

import com.btg.fondos_prueba.persistence.entity.FondoMongoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface FundMapper {
    @Mapping(source = "codigo", target = "code")
    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "montoMinimo", target = "amountMinimum")
    @Mapping(source = "categoria", target = "category")
    @Mapping(source = "activo", target = "active")
    @Mapping(source = "fechaCreacion", target = "dateCreation")
    FundDto toFundDto(FondoMongoEntity fondoMongoEntity);

    List<FundDto> toListFundDto(List<FondoMongoEntity> fondoMongoEntity);

}
