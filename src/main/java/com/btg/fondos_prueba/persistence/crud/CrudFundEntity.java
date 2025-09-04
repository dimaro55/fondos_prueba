package com.btg.fondos_prueba.persistence.crud;

import com.btg.fondos_prueba.persistence.entity.FondoMongoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CrudFundEntity extends MongoRepository<FondoMongoEntity,String> {
}
