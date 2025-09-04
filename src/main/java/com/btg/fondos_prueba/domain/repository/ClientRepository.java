package com.btg.fondos_prueba.domain.repository;

import com.btg.fondos_prueba.domain.dto.ClientDto;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    List<ClientDto> findAll();
    Optional<ClientDto> findById(String id);

    void deductFromBalance(String clientId, long amount);

    void addToBalance(String clientId, long amount);


}
