
package com.grupocomercialjgBackend.Service;

import com.grupocomercialjgBackend.DTO.ConfiguracionDTO;
import com.grupocomercialjgBackend.Model.Configuracion;
import com.grupocomercialjgBackend.Repository.ConfiguracionRepository;

import org.springframework.stereotype.Service;

@Service
public class ConfiguracionService {

    private final ConfiguracionRepository repository;

    public ConfiguracionService(ConfiguracionRepository repository) {
        this.repository = repository;
    }

    public ConfiguracionDTO obtener() {

        Configuracion configuracion = repository.findAll()
                .stream()
                .findFirst()
                .orElse(null);

        return convertirADTO(configuracion);
    }

    public ConfiguracionDTO guardar(ConfiguracionDTO dto) {

        Configuracion existente = repository.findAll()
                .stream()
                .findFirst()
                .orElse(null);

        Configuracion configuracion = convertirAEntidad(dto);

        if (existente != null) {
            configuracion.setId(existente.getId());
        } else {
            configuracion.setId(null);
        }

        Configuracion guardada = repository.save(configuracion);

        return convertirADTO(guardada);
    }

    private ConfiguracionDTO convertirADTO(Configuracion configuracion) {

        if (configuracion == null) {
            return null;
        }

        ConfiguracionDTO dto = new ConfiguracionDTO();

        dto.setId(configuracion.getId());
        dto.setNombreEmpresa(configuracion.getNombreEmpresa());
        dto.setTelefono(configuracion.getTelefono());
        dto.setCorreo(configuracion.getCorreo());
        dto.setWhatsapp(configuracion.getWhatsapp());
        dto.setDireccion(configuracion.getDireccion());
        dto.setHorario(configuracion.getHorario());
        dto.setFacebook(configuracion.getFacebook());
        dto.setInstagram(configuracion.getInstagram());

        return dto;
    }

    private Configuracion convertirAEntidad(ConfiguracionDTO dto) {

        Configuracion configuracion = new Configuracion();

        configuracion.setId(dto.getId());
        configuracion.setNombreEmpresa(dto.getNombreEmpresa());
        configuracion.setTelefono(dto.getTelefono());
        configuracion.setCorreo(dto.getCorreo());
        configuracion.setWhatsapp(dto.getWhatsapp());
        configuracion.setDireccion(dto.getDireccion());
        configuracion.setHorario(dto.getHorario());
        configuracion.setFacebook(dto.getFacebook());
        configuracion.setInstagram(dto.getInstagram());

        return configuracion;
    }
}
