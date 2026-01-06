package com.eapiis.main.service;

import java.util.List;

import com.eapiis.main.entity.Inventario;

public interface InventarioService {

    List<Inventario> listar();

    Inventario guardar(Inventario inventario);

    void eliminar(Long id);

    Inventario buscarPorId(Long id);

    Inventario obtenerPorId(Long id);

}
