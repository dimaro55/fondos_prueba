package com.btg.fondos_prueba.persistence.crud;

import com.btg.fondos_prueba.persistence.entity.TransaccionMongoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CrudTransactionEntity extends MongoRepository<TransaccionMongoEntity,String> {
}
