package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Counter;

@Repository
public interface CounterRepo extends JpaRepository<Counter, Integer>{

}
