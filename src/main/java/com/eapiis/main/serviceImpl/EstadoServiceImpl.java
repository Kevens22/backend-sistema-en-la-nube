package com.eapiis.main.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eapiis.main.entity.Estado;
import com.eapiis.main.repository.EstadoRepository;
import com.eapiis.main.service.EstadoService;

@Service
public class EstadoServiceImpl implements EstadoService {

    private final EstadoRepository repo;

    public EstadoServiceImpl(EstadoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Estado> listar() {
        return repo.findAll();
    }

    @Override
    public Estado guardar(Estado estado) {
        return repo.save(estado);
    }

    @Override
    public Estado obtenerPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
