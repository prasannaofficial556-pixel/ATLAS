package com.example.Atlas.repository;

import com.example.Atlas.entity.ReceiveEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReceiveRepository extends MongoRepository<ReceiveEntity,String> {
}
