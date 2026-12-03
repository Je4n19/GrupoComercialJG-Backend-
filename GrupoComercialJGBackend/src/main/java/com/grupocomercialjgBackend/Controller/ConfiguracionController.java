
package com.grupocomercialjgBackend.Controller;

import com.grupocomercialjgBackend.DTO.ConfiguracionDTO;
import com.grupocomercialjgBackend.Service.ConfiguracionService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/configuracion")
public class ConfiguracionController {

    private final ConfiguracionService service;

    public ConfiguracionController(ConfiguracionService service) {
        this.service = service;
    }

    @GetMapping
    public ConfiguracionDTO obtener() {
        return service.obtener();
    }

    @PostMapping
    public ConfiguracionDTO guardar(
            @RequestBody ConfiguracionDTO configuracion) {

        return service.guardar(configuracion);
    }
}
