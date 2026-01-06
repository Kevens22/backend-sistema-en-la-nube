package com.eapiis.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eapiis.main.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
