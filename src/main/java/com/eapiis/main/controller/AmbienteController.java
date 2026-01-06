package com.eapiis.main.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eapiis.main.entity.Ambiente;
import com.eapiis.main.service.AmbienteService;

@RestController
@RequestMapping("/api/ambientes")
@CrossOrigin(origins = "*")
public class AmbienteController {

    private final AmbienteService service;

    public AmbienteController(AmbienteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ambiente> listar() {
        return service.listar();
    }

    @PostMapping
    public Ambiente guardar(@RequestBody Ambiente ambiente) {
        return service.guardar(ambiente);
    }

    @GetMapping("/{id}")
    public Ambiente obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
