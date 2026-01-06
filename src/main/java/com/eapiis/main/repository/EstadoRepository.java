package com.eapiis.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eapiis.main.entity.Estado;

public interface EstadoRepository extends JpaRepository<Estado, Long> {
}
