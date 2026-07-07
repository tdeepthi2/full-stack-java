package com.example.cruddb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.cruddb.entity.Cruden;

@Repository
public interface crudrep extends JpaRepository<Cruden,Integer>{

}