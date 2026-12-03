
package com.grupocomercialjgBackend.Service;

import com.grupocomercialjgBackend.DTO.ProductoDTO;
import com.grupocomercialjgBackend.Model.Producto;
import com.grupocomercialjgBackend.Repository.ProductoRepository;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<ProductoDTO> listar() {
        return productoRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .toList();
    }

    public ProductoDTO obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Producto no encontrado con ID: " + id
                ));

        return convertirADTO(producto);
    }

    public ProductoDTO guardar(ProductoDTO dto) {
        Producto producto = convertirAEntidad(dto);

        producto.setId(null);

        Producto guardado = productoRepository.save(producto);

        return convertirADTO(guardado);
    }

    public ProductoDTO actualizar(Long id, ProductoDTO datos) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Producto no encontrado con ID: " + id
                ));

        producto.setNombre(datos.getNombre());
        producto.setMarca(datos.getMarca());
        producto.setCategoria(datos.getCategoria());
        producto.setPrecio(datos.getPrecio());
        producto.setStock(datos.getStock());
        producto.setDescripcion(datos.getDescripcion());
        producto.setImagen(datos.getImagen());
        producto.setImagen2(datos.getImagen2());
        producto.setModelo(datos.getModelo());
        producto.setDatosTecnicos(datos.getDatosTecnicos());

        Producto actualizado = productoRepository.save(producto);

        return convertirADTO(actualizado);
    }

    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Producto no encontrado con ID: " + id
                ));

        productoRepository.delete(producto);
    }

    private ProductoDTO convertirADTO(Producto producto) {
        ProductoDTO dto = new ProductoDTO();

        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setMarca(producto.getMarca());
        dto.setCategoria(producto.getCategoria());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        dto.setDescripcion(producto.getDescripcion());
        dto.setImagen(producto.getImagen());
        dto.setImagen2(producto.getImagen2());
        dto.setModelo(producto.getModelo());
        dto.setDatosTecnicos(producto.getDatosTecnicos());

        return dto;
    }

    private Producto convertirAEntidad(ProductoDTO dto) {
        Producto producto = new Producto();

        producto.setId(dto.getId());
        producto.setNombre(dto.getNombre());
        producto.setMarca(dto.getMarca());
        producto.setCategoria(dto.getCategoria());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setDescripcion(dto.getDescripcion());
        producto.setImagen(dto.getImagen());
        producto.setImagen2(dto.getImagen2());
        producto.setModelo(dto.getModelo());
        producto.setDatosTecnicos(dto.getDatosTecnicos());

        return producto;
    }
}
