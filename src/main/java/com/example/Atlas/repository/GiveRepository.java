package com.example.Atlas.repository;

import com.example.Atlas.entity.GiveEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GiveRepository extends MongoRepository<GiveEntity, String> {
    GiveEntity findByid(String id);
}
