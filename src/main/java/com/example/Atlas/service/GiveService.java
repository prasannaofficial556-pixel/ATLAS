package com.example.Atlas.service;

import com.example.Atlas.entity.GiveEntity;
import com.example.Atlas.repository.GiveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GiveService{

    @Autowired
    private GiveRepository giveRepository;

    public List<GiveEntity> getAllGives() {
        return giveRepository.findAll();
    }
    public void deleteGive(String id) {
        giveRepository.deleteById(id);
    }
    public void delete(String id){
         giveRepository.deleteById(id);

    }
    public GiveEntity saveGive(GiveEntity give) {
        return giveRepository.save(give);
    }
}
