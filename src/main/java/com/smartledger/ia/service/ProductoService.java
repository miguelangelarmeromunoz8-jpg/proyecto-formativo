package com.smartledger.ia.service;

import com.smartledger.ia.dto.ProductoDTO;
import com.smartledger.ia.model.Categoria;
import com.smartledger.ia.model.Producto;
import com.smartledger.ia.repository.CategoriaRepository;
import com.smartledger.ia.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<ProductoDTO> listar(String nombre, Long categoriaId) {
        List<Producto> productos;

        if (nombre != null && !nombre.isBlank()) {
            productos = productoRepository.findByActivoTrueAndNombreContainingIgnoreCase(nombre);
        } else if (categoriaId != null) {
            productos = productoRepository.findByActivoTrueAndCategoriaId(categoriaId);
        } else {
            productos = productoRepository.findByActivoTrue();
        }

        return productos.stream().map(this::convertirADTO).toList();
    }

    public ProductoDTO obtener(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con id: " + id));
        return convertirADTO(producto);
    }

    public ProductoDTO crear(ProductoDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new NoSuchElementException("Categoria no encontrada con id: " + dto.getCategoriaId()));

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock() != null ? dto.getStock() : 0);
        producto.setStockMinimo(dto.getStockMinimo() != null ? dto.getStockMinimo() : 5);
        producto.setCategoria(categoria);
        producto.setActivo(true);
        producto.setFechaCreacion(LocalDateTime.now());
        producto.setFechaActualizacion(LocalDateTime.now());

        return convertirADTO(productoRepository.save(producto));
    }

    public ProductoDTO actualizar(Long id, ProductoDTO dto) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con id: " + id));

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new NoSuchElementException("Categoria no encontrada con id: " + dto.getCategoriaId()));

        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStockMinimo(dto.getStockMinimo() != null ? dto.getStockMinimo() : producto.getStockMinimo());
        producto.setCategoria(categoria);
        producto.setFechaActualizacion(LocalDateTime.now());

        return convertirADTO(productoRepository.save(producto));
    }

    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con id: " + id));
        producto.setActivo(false);
        productoRepository.save(producto);
    }

    public List<ProductoDTO> stockBajo() {
        return productoRepository.findProductosConStockBajo().stream()
                .map(this::convertirADTO)
                .toList();
    }

    public ProductoDTO convertirADTO(Producto producto) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());
        dto.setStockMinimo(producto.getStockMinimo());
        dto.setCategoriaId(producto.getCategoria() != null ? producto.getCategoria().getId() : null);
        dto.setCategoriaNombre(producto.getCategoria() != null ? producto.getCategoria().getNombre() : null);
        dto.setActivo(producto.getActivo());
        dto.setStockBajo(producto.getStock() <= producto.getStockMinimo());
        return dto;
    }
}