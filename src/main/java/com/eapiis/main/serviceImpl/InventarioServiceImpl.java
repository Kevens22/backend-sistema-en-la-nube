package com.eapiis.main.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.eapiis.main.entity.Inventario;
import com.eapiis.main.repository.InventarioRepository;
import com.eapiis.main.service.InventarioService;

@Service
public class InventarioServiceImpl implements InventarioService {

    private final InventarioRepository repo;

    public InventarioServiceImpl(InventarioRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Inventario> listar() {
        return repo.findAll();
    }

    @Override
    public Inventario guardar(Inventario inventario) {
        return repo.save(inventario);
    }

    public Inventario obtenerPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Inventario buscarPorId(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }
}
