package com.example.student.service;

import com.example.student.entity.SEntity;
import com.example.student.repo.Srepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class Sservice {
    @Autowired
    private Srepo repo;
    public SEntity storeData(SEntity s){
        if(s.getAge()>0){
            return repo.save(s);
        }
        return null;
    }
    @GetMapping()
    public List<SEntity> getAll(){
        return repo.findAll();
    }

}
