package com.btg.fondos_prueba.web.controller;


import com.btg.fondos_prueba.domain.dto.TransactionDto;
import com.btg.fondos_prueba.domain.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/transacciones")
@CrossOrigin(origins = "http://localhost:4200")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<List<TransactionDto>> getAllTransaction() {
        return ResponseEntity.ok(transactionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<TransactionDto>> getTransactionById(@PathVariable String id) {
        return ResponseEntity.ok(transactionService.findById(id));
    }

    @PostMapping
    public ResponseEntity<TransactionDto> createTransaction(@Valid @RequestBody  TransactionDto transactionDto) {
        TransactionDto createdTransaction = transactionService.save(transactionDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTransaction);
    }


}
