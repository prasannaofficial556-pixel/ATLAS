package com.example.Atlas.service;


import com.example.Atlas.entity.ReceiveEntity;
import com.example.Atlas.repository.ReceiveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReceiveService {

    @Autowired
    private ReceiveRepository receiveRepository;

    public List<ReceiveEntity> getdetails(){
        return receiveRepository.findAll();
    }
    public ReceiveEntity savedetails(ReceiveEntity receiveEntity){
        return receiveRepository.save(receiveEntity);
    }
    public void deletedetails(String id){
        receiveRepository.deleteById(id);
    }
}
