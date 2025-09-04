package com.btg.fondos_prueba.persistence.crud;

import com.btg.fondos_prueba.persistence.entity.ClienteMongoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CrudClientEntity extends MongoRepository<ClienteMongoEntity,String> {
}
