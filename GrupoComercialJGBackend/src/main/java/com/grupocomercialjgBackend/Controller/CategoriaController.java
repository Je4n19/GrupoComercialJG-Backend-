
package com.grupocomercialjgBackend.Controller;

import com.grupocomercialjgBackend.DTO.CategoriaDTO;
import com.grupocomercialjgBackend.Service.CategoriaService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<CategoriaDTO> listar() {
        return categoriaService.listar();
    }

    @PostMapping
    public CategoriaDTO guardar(@RequestBody CategoriaDTO categoria) {
        categoria.setId(null);
        return categoriaService.guardar(categoria);
    }

    @GetMapping("/{id}")
    public CategoriaDTO obtenerPorId(@PathVariable Long id) {
        return categoriaService.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public CategoriaDTO actualizar(
            @PathVariable Long id,
            @RequestBody CategoriaDTO categoria) {

        categoria.setId(id);
        return categoriaService.guardar(categoria);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
    }
}
