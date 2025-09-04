package com.btg.fondos_prueba.web.controller;


import com.btg.fondos_prueba.domain.dto.ClientDto;
import com.btg.fondos_prueba.domain.service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClientController {

    private final ClientService clienteService;

    public ClientController(ClientService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public ResponseEntity<List<ClientDto>> getAllClients() {
        return ResponseEntity.ok(clienteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<ClientDto>> getClientById(@PathVariable String id) {
        return ResponseEntity.ok(clienteService.findById(id));
    }
}
