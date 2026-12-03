
package com.grupocomercialjgBackend.Service;

import com.grupocomercialjgBackend.DTO.CategoriaDTO;
import com.grupocomercialjgBackend.Model.Categoria;
import com.grupocomercialjgBackend.Repository.CategoriaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaDTO> listar() {
        return categoriaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public CategoriaDTO guardar(CategoriaDTO dto) {
        Categoria categoria = convertirAEntidad(dto);

        Categoria guardada = categoriaRepository.save(categoria);

        return convertirADTO(guardada);
    }

    public CategoriaDTO obtenerPorId(Long id) {
        return categoriaRepository.findById(id)
                .map(this::convertirADTO)
                .orElse(null);
    }

    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }

    private CategoriaDTO convertirADTO(Categoria categoria) {
        return new CategoriaDTO(
                categoria.getId(),
                categoria.getGrupo(),
                categoria.getNombre(),
                categoria.getDescripcion()
        );
    }

    private Categoria convertirAEntidad(CategoriaDTO dto) {
        Categoria categoria = new Categoria();

        categoria.setId(dto.getId());
        categoria.setGrupo(dto.getGrupo());
        categoria.setNombre(dto.getNombre());
        categoria.setDescripcion(dto.getDescripcion());

        return categoria;
    }
}
