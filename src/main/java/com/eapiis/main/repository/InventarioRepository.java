package com.eapiis.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eapiis.main.entity.Inventario;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {
}
