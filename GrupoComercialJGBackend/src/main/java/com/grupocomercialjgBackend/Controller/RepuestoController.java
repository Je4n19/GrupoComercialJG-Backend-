
package com.grupocomercialjgBackend.Controller;

import com.grupocomercialjgBackend.DTO.RepuestoDTO;
import com.grupocomercialjgBackend.Service.RepuestoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/repuestos")
public class RepuestoController {

    private final RepuestoService repuestoService;

    public RepuestoController(RepuestoService repuestoService) {
        this.repuestoService = repuestoService;
    }

    @GetMapping
    public List<RepuestoDTO> listar() {
        return repuestoService.listar();
    }

    @PostMapping
    public RepuestoDTO guardar(@RequestBody RepuestoDTO repuesto) {
        return repuestoService.guardar(repuesto);
    }

    @GetMapping("/{id}")
    public RepuestoDTO obtenerPorId(@PathVariable Long id) {
        return repuestoService.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public RepuestoDTO actualizar(
            @PathVariable Long id,
            @RequestBody RepuestoDTO repuesto) {

        return repuestoService.actualizar(id, repuesto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repuestoService.eliminar(id);
    }
}
