package com.example.Atlas.service;

import com.example.Atlas.entity.TSEntity;
import com.example.Atlas.repository.TSRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TSService {

    @Autowired
    private TSRepository tsRepository;

    public List<TSEntity> getDetails(){
        return tsRepository.findAll();
    }
}
