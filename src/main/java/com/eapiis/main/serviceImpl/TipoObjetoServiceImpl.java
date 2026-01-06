package com.eapiis.main.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eapiis.main.entity.TipoObjeto;
import com.eapiis.main.repository.TipoObjetoRepository;
import com.eapiis.main.service.TipoObjetoService;

@Service
public class TipoObjetoServiceImpl implements TipoObjetoService {

    private final TipoObjetoRepository repo;

    public TipoObjetoServiceImpl(TipoObjetoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<TipoObjeto> listar() {
        return repo.findAll();
    }

    @Override
    public TipoObjeto guardar(TipoObjeto tipoObjeto) {
        return repo.save(tipoObjeto);
    }

    @Override
    public TipoObjeto obtenerPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
