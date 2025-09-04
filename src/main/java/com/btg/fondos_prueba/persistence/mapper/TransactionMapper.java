package com.btg.fondos_prueba.persistence.mapper;

import com.btg.fondos_prueba.domain.dto.TransactionDto;
import com.btg.fondos_prueba.persistence.entity.TransaccionMongoEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    @Mapping(source = "vinculacionId", target = "linkageId")
    @Mapping(source = "clienteId", target = "clientId")
    @Mapping(source = "fondoId", target = "fundId")
    @Mapping(source = "tipo", target = "type")
    @Mapping(source = "monto", target = "amount")
    @Mapping(source = "metodoNotificacion", target = "methodNotification")
    @Mapping(source = "fecha", target = "dateCreation")

    TransactionDto toTransactionDto(TransaccionMongoEntity transaccionMongoEntity);

    List<TransactionDto> toListTransactionDto(List<TransaccionMongoEntity> transaccionMongoEntity);

    @InheritInverseConfiguration
    TransaccionMongoEntity toTransaction(TransactionDto transactionDto);
}
