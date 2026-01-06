package com.eapiis.main.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eapiis.main.entity.Ambiente;
import com.eapiis.main.repository.AmbienteRepository;
import com.eapiis.main.service.AmbienteService;

@Service
public class AmbienteServiceImpl implements AmbienteService {

    private final AmbienteRepository repo;

    public AmbienteServiceImpl(AmbienteRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Ambiente> listar() {
        return repo.findAll();
    }

    @Override
    public Ambiente guardar(Ambiente ambiente) {
        return repo.save(ambiente);
    }

    @Override
    public Ambiente obtenerPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
