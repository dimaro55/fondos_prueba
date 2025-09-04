package com.btg.fondos_prueba.domain.repository;

import com.btg.fondos_prueba.domain.dto.TransactionDto;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    List<TransactionDto> findAll();
    Optional<TransactionDto> findById(String id);
    TransactionDto save(TransactionDto transactionDto);
}
