package com.example.demo.features.gastos_operativos.repository;

import com.example.demo.core.entidades.GastoOperativo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GastoOperativoRepository extends JpaRepository<GastoOperativo, Integer> {
}
