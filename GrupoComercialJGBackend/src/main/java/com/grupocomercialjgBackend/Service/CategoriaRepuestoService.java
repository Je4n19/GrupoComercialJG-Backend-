
package com.grupocomercialjgBackend.Service;

import com.grupocomercialjgBackend.DTO.CategoriaRepuestoDTO;
import com.grupocomercialjgBackend.Model.CategoriaRepuesto;
import com.grupocomercialjgBackend.Repository.CategoriaRepuestoRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaRepuestoService {

    private final CategoriaRepuestoRepository repository;

    public CategoriaRepuestoService(CategoriaRepuestoRepository repository) {
        this.repository = repository;
    }

    public List<CategoriaRepuestoDTO> listar() {

        return repository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public CategoriaRepuestoDTO guardar(CategoriaRepuestoDTO dto) {

        CategoriaRepuesto categoria = convertirAEntidad(dto);

        CategoriaRepuesto guardada = repository.save(categoria);

        return convertirADTO(guardada);
    }

    public CategoriaRepuestoDTO obtenerPorId(Long id) {

        CategoriaRepuesto categoria = repository.findById(id)
                .orElse(null);

        return convertirADTO(categoria);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    private CategoriaRepuestoDTO convertirADTO(
            CategoriaRepuesto categoria) {

        if (categoria == null) {
            return null;
        }

        CategoriaRepuestoDTO dto = new CategoriaRepuestoDTO();

        dto.setId(categoria.getId());
        dto.setNombre(categoria.getNombre());
        dto.setDescripcion(categoria.getDescripcion());

        return dto;
    }

    private CategoriaRepuesto convertirAEntidad(
            CategoriaRepuestoDTO dto) {

        CategoriaRepuesto categoria = new CategoriaRepuesto();

        categoria.setId(dto.getId());
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());

        return categoria;
    }
}
