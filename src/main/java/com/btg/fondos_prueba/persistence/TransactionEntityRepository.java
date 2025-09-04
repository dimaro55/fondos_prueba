package com.btg.fondos_prueba.persistence;

import com.btg.fondos_prueba.domain.dto.TransactionDto;
import com.btg.fondos_prueba.domain.repository.TransactionRepository;
import com.btg.fondos_prueba.persistence.crud.CrudTransactionEntity;
import com.btg.fondos_prueba.persistence.mapper.TransactionMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TransactionEntityRepository implements TransactionRepository {

    private final CrudTransactionEntity crudTransactionEntity;
    private final TransactionMapper transactionMapper;

    public TransactionEntityRepository(CrudTransactionEntity crudTransactionEntity, TransactionMapper transactionMapper) {
        this.crudTransactionEntity = crudTransactionEntity;
        this.transactionMapper = transactionMapper;
    }

    @Override
    public List<TransactionDto> findAll() {
        return transactionMapper.toListTransactionDto(crudTransactionEntity.findAll());
    }

    @Override
    public Optional<TransactionDto> findById(String id) {
        return Optional.ofNullable(transactionMapper.toTransactionDto(crudTransactionEntity.findById(id).orElse(null)));
    }

    @Override
    public TransactionDto save(TransactionDto transactionDto) {
        return transactionMapper.toTransactionDto(crudTransactionEntity.save(transactionMapper.toTransaction(transactionDto)));
    }
}
