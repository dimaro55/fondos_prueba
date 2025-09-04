package com.btg.fondos_prueba.web.controller;

import com.btg.fondos_prueba.domain.dto.FundDto;
import com.btg.fondos_prueba.domain.service.FundService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/fondos")
public class FundController {
    private final FundService fundService;

    public FundController(FundService fundService) {
        this.fundService = fundService;
    }

    @GetMapping
    public ResponseEntity<List<FundDto>> getAllFunds() {
        return ResponseEntity.ok(fundService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<FundDto>> getFundById(@PathVariable String id) {
        return ResponseEntity.ok(fundService.findById(id));
    }


}
