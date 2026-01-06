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

import com.eapiis.main.entity.TipoObjeto;
import com.eapiis.main.service.TipoObjetoService;

@RestController
@RequestMapping("/api/tipo-objetos")
@CrossOrigin(origins = "*")
public class TipoObjetoController {

    private final TipoObjetoService service;

    public TipoObjetoController(TipoObjetoService service) {
        this.service = service;
    }

    @GetMapping
    public List<TipoObjeto> listar() {
        return service.listar();
    }

    @PostMapping
    public TipoObjeto guardar(@RequestBody TipoObjeto tipoObjeto) {
        return service.guardar(tipoObjeto);
    }

    @GetMapping("/{id}")
    public TipoObjeto obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
