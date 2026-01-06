package com.eapiis.main.service;

import java.util.List;

import com.eapiis.main.entity.TipoObjeto;

public interface TipoObjetoService {

    List<TipoObjeto> listar();

    TipoObjeto guardar(TipoObjeto tipoObjeto);

    TipoObjeto obtenerPorId(Long id);

    void eliminar(Long id);
}
