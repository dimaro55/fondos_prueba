package com.btg.fondos_prueba.persistence.crud;

import com.btg.fondos_prueba.persistence.entity.VinculacionMongoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CrudLinkageEntity extends MongoRepository<VinculacionMongoEntity,String> {
}
