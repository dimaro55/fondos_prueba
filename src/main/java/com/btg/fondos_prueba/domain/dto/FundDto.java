package com.btg.fondos_prueba.domain.dto;


import com.btg.fondos_prueba.domain.enums.CategoriaEnum;

import java.time.Instant;


public record FundDto (
     String id,
     String code,
     String name,
     long amountMinimum,
     CategoriaEnum category,
     boolean active,
     Instant dateCreation
){}
