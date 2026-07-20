package com.example.Atlas.auth;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MainUserRepository extends MongoRepository<MainUserEntity,String> {
    Optional<MainUserEntity> findByusername(String username);
}
