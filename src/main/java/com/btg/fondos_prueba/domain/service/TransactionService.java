package com.btg.fondos_prueba.domain.service;

import com.btg.fondos_prueba.domain.dto.ClientDto;
import com.btg.fondos_prueba.domain.dto.FundDto;
import com.btg.fondos_prueba.domain.dto.LinkageDto;
import com.btg.fondos_prueba.domain.dto.TransactionDto;
import com.btg.fondos_prueba.domain.enums.StateEnum;
import com.btg.fondos_prueba.domain.enums.TypeTransaction;
import com.btg.fondos_prueba.domain.repository.ClientRepository;
import com.btg.fondos_prueba.domain.repository.FundRepository;
import com.btg.fondos_prueba.domain.repository.LinkageRepository;
import com.btg.fondos_prueba.domain.repository.TransactionRepository;
import com.btg.fondos_prueba.web.exceptions.CustomNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final ClientRepository clientRepository;
    private final FundRepository fundRepository;

    private final LinkageRepository repositorioVinculacion;

    public TransactionService(TransactionRepository transactionRepository, ClientRepository clientRepository, FundRepository fundRepository, LinkageRepository repositorioVinculacion) {
        this.transactionRepository = transactionRepository;
        this.clientRepository = clientRepository;
        this.fundRepository = fundRepository;
        this.repositorioVinculacion = repositorioVinculacion;
    }

    public List<TransactionDto> findAll(){
        return this.transactionRepository.findAll();
    }

    public Optional<TransactionDto> findById(String id){
        return this.transactionRepository.findById(id);
    }

    public TransactionDto save(TransactionDto transactionDto){

        ClientDto clientDto = this.clientRepository.findById(transactionDto.clientId()).orElseThrow(() -> new IllegalArgumentException("Client not found"));
        FundDto fundDto = this.fundRepository.findById(transactionDto.fundId()).orElseThrow(() -> new IllegalArgumentException("Fund not found"));

        if (!fundDto.active()) {
            throw new CustomNotFoundException("Estado Fondo","Fondo " + transactionDto.fundId() + " no está activo");
        }

        if (transactionDto.amount() < fundDto.amountMinimum()) {
            throw new CustomNotFoundException("Monto","El monto debe ser mayor o igual al monto mínimo del fondo");
        }

        LinkageDto linkage;


        if (transactionDto.type() == TypeTransaction.VINCULACION){
             linkage = new LinkageDto( null,  clientDto,fundDto, transactionDto.amount(), StateEnum.ACTIVO,  Instant.now(), null);
            clientRepository.deductFromBalance(clientDto.id(), transactionDto.amount());
        }else{
            LinkageDto currentLinkage = repositorioVinculacion.findById(transactionDto.linkageId()).orElseThrow(() -> new IllegalArgumentException("Vinculación no encontrada"));
            linkage = new LinkageDto( currentLinkage.id(),  clientDto,fundDto, 0, StateEnum.INACTIVO,  currentLinkage.dateCreation(), Instant.now());
            clientRepository.addToBalance(clientDto.id(), currentLinkage.amount());
        }

        LinkageDto vinculacion = repositorioVinculacion.save(linkage);

        TransactionDto transaction = new TransactionDto(
                null,
                vinculacion.id(),
                fundDto.id(),
                clientDto.id(),
                transactionDto.type(),
                transactionDto.amount(),
                transactionDto.methodNotification(),
                Instant.now()
        );

        return this.transactionRepository.save(transaction);
    }
}
