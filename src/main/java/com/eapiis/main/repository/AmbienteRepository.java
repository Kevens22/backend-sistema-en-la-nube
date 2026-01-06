package com.eapiis.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eapiis.main.entity.Ambiente;

public interface AmbienteRepository extends JpaRepository<Ambiente, Long> {
}
