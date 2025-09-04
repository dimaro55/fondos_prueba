package com.btg.fondos_prueba.domain.dto;



import com.btg.fondos_prueba.domain.enums.StateEnum;

import java.time.Instant;


public record LinkageDto(
         String id,
         ClientDto clientId,
         FundDto fundId,
         long amount,
         StateEnum state,
         Instant dateCreation,
         Instant dateCancellation
) { }
