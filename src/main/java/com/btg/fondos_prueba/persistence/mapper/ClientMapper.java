package com.btg.fondos_prueba.persistence.mapper;

import com.btg.fondos_prueba.domain.dto.ClientDto;
import com.btg.fondos_prueba.domain.dto.LinkageDto;
import com.btg.fondos_prueba.persistence.entity.ClienteMongoEntity;
import com.btg.fondos_prueba.persistence.entity.VinculacionMongoEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientMapper {

    @Mapping(source = "nombre", target = "name")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "telefono", target = "phone")
    @Mapping(source = "saldo", target = "balance")
    @Mapping(source = "preferenciaNotificacion", target = "preferenceNotification")

    ClientDto toClientDto(ClienteMongoEntity clienteMongoEntity);

    List<ClientDto> toListClientDto(List<ClienteMongoEntity> clienteMongoEntity);
    @InheritInverseConfiguration
    ClienteMongoEntity toClient(ClientDto clientDto);
}
