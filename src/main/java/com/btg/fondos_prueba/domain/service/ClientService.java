package com.btg.fondos_prueba.domain.service;

import com.btg.fondos_prueba.domain.dto.ClientDto;
import com.btg.fondos_prueba.domain.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository clienteRepository;

    public ClientService(ClientRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClientDto> findAll(){
        return this.clienteRepository.findAll();
    }

    public Optional<ClientDto> findById(String id){
        return this.clienteRepository.findById(id);
    }
}
