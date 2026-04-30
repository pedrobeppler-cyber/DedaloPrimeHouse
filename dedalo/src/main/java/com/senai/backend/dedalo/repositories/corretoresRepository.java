package com.senai.backend.dedalo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.backend.dedalo.Models.corretores;

@Repository
public interface corretoresRepository extends JpaRepository<corretores, Integer>{
    
}
