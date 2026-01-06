package com.eapiis.main.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.eapiis.main.Dto.InventarioPorCategoriaDTO;
import com.eapiis.main.entity.Inventario;
import com.eapiis.main.service.InventarioService;

@RestController
@RequestMapping("/api/inventario")
@CrossOrigin(origins = "*")
public class InventarioController {

    private final InventarioService service;

    public InventarioController(InventarioService service) {
        this.service = service;
    }

    // ✅ Ruta para obtener inventario agrupado por categorías
    @GetMapping("/categorias")
    public ResponseEntity<Map<String, List<InventarioPorCategoriaDTO>>> inventarioAgrupadoPorCategoria() {
        List<Inventario> inventarios = service.listar();

        Map<String, List<InventarioPorCategoriaDTO>> agrupado = new HashMap<>();

        for (Inventario inv : inventarios) {
            String categoria = inv.getTipoObjeto().getNombre(); // Obtener nombre de la categoría

            InventarioPorCategoriaDTO dto = new InventarioPorCategoriaDTO(
                    categoria,
                    inv.getCodigo(),
                    inv.getDescripcion(),
                    inv.getAmbiente().getNombre(),
                    inv.getEstado().getDescripcion()
            );

            agrupado.computeIfAbsent(categoria, k -> new ArrayList<>()).add(dto);
        }

        return ResponseEntity.ok(agrupado);
    }

    // ✅ Ruta para listar todos los inventarios
    @GetMapping
    public List<Inventario> listar() {
        return service.listar();
    }

    // ✅ Ruta para guardar un nuevo inventario
    @PostMapping
    public Inventario guardar(@RequestBody Inventario inventario) {
        return service.guardar(inventario);
    }

    // ✅ Ruta modificada para evitar conflicto con /categorias
    @GetMapping("/{id}")
    public Inventario obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // ✅ Ruta para eliminar inventario por id
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @PutMapping("/{id}")
    public Inventario actualizar(@PathVariable Long id, @RequestBody Inventario inventario) {
        Inventario existente = service.obtenerPorId(id);
        if (existente != null) {
            inventario.setId(id);
            return service.guardar(inventario);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inventario no encontrado");
        }
    }

}
