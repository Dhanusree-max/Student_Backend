package com.example.student.repo;

import com.example.student.entity.SEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Srepo extends JpaRepository<SEntity,Integer> {


}
