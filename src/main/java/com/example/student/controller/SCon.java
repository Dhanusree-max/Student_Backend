package com.example.student.controller;

import com.example.student.entity.SEntity;
import com.example.student.service.Sservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Scanner;

@RestController
public class SCon {
    @Autowired
    private Sservice ser;
    @PostMapping("/add")
    public SEntity add(@RequestBody SEntity s){
        return ser.storeData(s);
    }
    @GetMapping("/getAll")
    public List<SEntity> getAll(){
        return ser.getAll();
    }
}
