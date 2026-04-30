package com.senai.backend.dedalo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.backend.dedalo.Models.imoveis;

@Repository
public interface imovelRepository extends JpaRepository <imoveis, Integer> {
    
}
