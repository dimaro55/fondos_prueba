package com.btg.fondos_prueba.persistence;

import com.btg.fondos_prueba.domain.dto.ClientDto;
import com.btg.fondos_prueba.domain.repository.ClientRepository;
import com.btg.fondos_prueba.persistence.crud.CrudClientEntity;
import com.btg.fondos_prueba.persistence.mapper.ClientMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public class ClientEntityRepository implements ClientRepository {


    private final CrudClientEntity crudClientEntity;
    private final ClientMapper clientMapper;

    public ClientEntityRepository( CrudClientEntity crudClientEntity, ClientMapper clientMapper) {
        this.crudClientEntity = crudClientEntity;
        this.clientMapper = clientMapper;
    }

    @Override
    public List<ClientDto> findAll() {
        return clientMapper.toListClientDto(crudClientEntity.findAll());
    }

    @Override
    public Optional<ClientDto> findById(String id) {
        return Optional.ofNullable(clientMapper.toClientDto(crudClientEntity.findById(id).orElse(null)));
    }

    @Override
    public void deductFromBalance(String clientId, long amount) {
        Optional<ClientDto> clientOpt = findById(clientId);
        if (clientOpt.isPresent()) {
            ClientDto client = clientOpt.get();
            long newBalance = client.balance() - amount;
            ClientDto updatedClient = new ClientDto(
                    client.id(),
                    client.name(),
                    client.email(),
                    client.phone(),
                    newBalance,
                    client.preferenceNotification()
            );
            crudClientEntity.save(clientMapper.toClient(updatedClient));
        }
    }

    @Override
    public void addToBalance(String clientId, long amount) {
        Optional<ClientDto> clientOpt = findById(clientId);
        if (clientOpt.isPresent()) {
            ClientDto client = clientOpt.get();
            long newBalance = client.balance() + amount;
            ClientDto updatedClient = new ClientDto(
                    client.id(),
                    client.name(),
                    client.email(),
                    client.phone(),
                    newBalance,
                    client.preferenceNotification()
            );
            crudClientEntity.save(clientMapper.toClient(updatedClient));
        }
    }
}
