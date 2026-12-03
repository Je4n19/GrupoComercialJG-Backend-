
package com.grupocomercialjgBackend.Controller;

import com.grupocomercialjgBackend.DTO.CategoriaRepuestoDTO;
import com.grupocomercialjgBackend.Service.CategoriaRepuestoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias-repuesto")
public class CategoriaRepuestoController {

    private final CategoriaRepuestoService service;

    public CategoriaRepuestoController(CategoriaRepuestoService service) {
        this.service = service;
    }

    @GetMapping
    public List<CategoriaRepuestoDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public CategoriaRepuestoDTO guardar(
            @RequestBody CategoriaRepuestoDTO categoria) {

        categoria.setId(null);

        return service.guardar(categoria);
    }

    @GetMapping("/{id}")
    public CategoriaRepuestoDTO obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public CategoriaRepuestoDTO actualizar(
            @PathVariable Long id,
            @RequestBody CategoriaRepuestoDTO categoria) {

        categoria.setId(id);

        return service.guardar(categoria);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
