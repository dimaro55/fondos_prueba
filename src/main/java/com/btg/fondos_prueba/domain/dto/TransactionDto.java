package com.btg.fondos_prueba.domain.dto;


import com.btg.fondos_prueba.domain.enums.TypeTransaction;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record TransactionDto(
         String id,

         String linkageId,
         @NotBlank
         String fundId,
         @NotBlank
         String clientId,
         @NotNull
         TypeTransaction type,
         @NotNull
         long amount,
         String methodNotification,
         Instant dateCreation
) { }
