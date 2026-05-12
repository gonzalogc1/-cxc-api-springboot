package com.example.demo.features.cortes_caja.repository;

import com.example.demo.core.entidades.CorteCaja;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CorteCajaRepository extends JpaRepository<CorteCaja, Integer> {
}
