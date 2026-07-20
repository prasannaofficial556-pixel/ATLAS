package com.example.Atlas.repository;
import org.springframework.stereotype.Repository;
import com.example.Atlas.entity.UserEntity;

import org.springframework.data.mongodb.repository.MongoRepository;

@Repository
public interface UserRepository extends MongoRepository<UserEntity,String> {
}
