package com.example.Atlas.service;

import com.example.Atlas.entity.UserEntity;
import com.example.Atlas.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService{

    @Autowired
private UserRepository ue;

    public UserEntity saveUser(UserEntity user) {
        return ue.save(user);
    }

    public List<UserEntity> getdetails() {
        return ue.findAll();
    }
}
