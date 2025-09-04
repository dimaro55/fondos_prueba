package com.btg.fondos_prueba.persistence.mapper;

import com.btg.fondos_prueba.domain.dto.LinkageDto;
import com.btg.fondos_prueba.persistence.entity.VinculacionMongoEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")

public interface LinkageMapper {
    @Mapping(source = "clienteId", target = "clientId")
    @Mapping(source = "fondoId", target = "fundId")
    @Mapping(source = "monto", target = "amount")
    @Mapping(source = "estado", target = "state")
    @Mapping(source = "fechaApertura", target = "dateCreation")
    @Mapping(source = "fechaCancelacion", target = "dateCancellation")

    LinkageDto toLinkageDto(VinculacionMongoEntity vinculacionMongoEntity);

    List<LinkageDto> toListLinkageDto(List<VinculacionMongoEntity> vinculacionMongoEntity);


    @InheritInverseConfiguration
    VinculacionMongoEntity toLinkage(LinkageDto linkageDto);

}
