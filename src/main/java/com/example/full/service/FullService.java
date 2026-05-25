package com.example.full.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.full.entity.FullEntity;
import com.example.full.repository.FullRepository;

@Service
public class FullService {

    @Autowired
    private FullRepository repo;

    public FullEntity saveEmployee(FullEntity entity){
        return repo.save(entity);
    }

    public List<FullEntity> getAllEmployees(){
        return repo.findAll();
    }

    public void deleteEmployee(int id){
        repo.deleteById(id);
    }
    
}
