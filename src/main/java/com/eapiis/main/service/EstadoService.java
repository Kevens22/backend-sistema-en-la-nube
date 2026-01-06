package com.eapiis.main.service;

import java.util.List;

import com.eapiis.main.entity.Estado;

public interface EstadoService {

    List<Estado> listar();

    Estado guardar(Estado estado);

    Estado obtenerPorId(Long id);

    void eliminar(Long id);
}
