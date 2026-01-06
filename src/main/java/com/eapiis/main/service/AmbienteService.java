package com.eapiis.main.service;

import java.util.List;

import com.eapiis.main.entity.Ambiente;

public interface AmbienteService {

    List<Ambiente> listar();

    Ambiente guardar(Ambiente ambiente);

    Ambiente obtenerPorId(Long id);

    void eliminar(Long id);
}
