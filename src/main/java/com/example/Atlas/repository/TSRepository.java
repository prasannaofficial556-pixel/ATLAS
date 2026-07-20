package com.example.Atlas.repository;

import com.example.Atlas.entity.TSEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TSRepository extends MongoRepository<TSEntity,String> {
}
