
package com.grupocomercialjgBackend.Service;

import com.grupocomercialjgBackend.DTO.RepuestoDTO;
import com.grupocomercialjgBackend.Model.Repuesto;
import com.grupocomercialjgBackend.Repository.RepuestoRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class RepuestoService {

    private final RepuestoRepository repuestoRepository;

    public RepuestoService(RepuestoRepository repuestoRepository) {
        this.repuestoRepository = repuestoRepository;
    }

    public List<RepuestoDTO> listar() {
        return repuestoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public RepuestoDTO guardar(RepuestoDTO dto) {
        Repuesto repuesto = convertirAEntidad(dto);

        repuesto.setId(null);

        Repuesto guardado = repuestoRepository.save(repuesto);

        return convertirADTO(guardado);
    }

    public RepuestoDTO obtenerPorId(Long id) {
        Repuesto repuesto = repuestoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Repuesto no encontrado con ID: " + id
                ));

        return convertirADTO(repuesto);
    }

    public RepuestoDTO actualizar(Long id, RepuestoDTO datos) {
        Repuesto repuesto = repuestoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Repuesto no encontrado con ID: " + id
                ));

        repuesto.setNombre(datos.getNombre());
        repuesto.setMarca(datos.getMarca());
        repuesto.setCategoria(datos.getCategoria());
        repuesto.setPrecio(datos.getPrecio());
        repuesto.setStock(datos.getStock());
        repuesto.setDescripcion(datos.getDescripcion());
        repuesto.setImagen(datos.getImagen());

        Repuesto actualizado = repuestoRepository.save(repuesto);

        return convertirADTO(actualizado);
    }

    public void eliminar(Long id) {
        Repuesto repuesto = repuestoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Repuesto no encontrado con ID: " + id
                ));

        repuestoRepository.delete(repuesto);
    }

    private RepuestoDTO convertirADTO(Repuesto repuesto) {
        RepuestoDTO dto = new RepuestoDTO();

        dto.setId(repuesto.getId());
        dto.setNombre(repuesto.getNombre());
        dto.setMarca(repuesto.getMarca());
        dto.setCategoria(repuesto.getCategoria());
        dto.setPrecio(repuesto.getPrecio());
        dto.setStock(repuesto.getStock());
        dto.setDescripcion(repuesto.getDescripcion());
        dto.setImagen(repuesto.getImagen());

        return dto;
    }

    private Repuesto convertirAEntidad(RepuestoDTO dto) {
        Repuesto repuesto = new Repuesto();

        repuesto.setId(dto.getId());
        repuesto.setNombre(dto.getNombre());
        repuesto.setMarca(dto.getMarca());
        repuesto.setCategoria(dto.getCategoria());
        repuesto.setPrecio(dto.getPrecio());
        repuesto.setStock(dto.getStock());
        repuesto.setDescripcion(dto.getDescripcion());
        repuesto.setImagen(dto.getImagen());

        return repuesto;
    }
}
