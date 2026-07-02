package com.smartledger.ia.service;

import com.smartledger.ia.dto.MovimientoRequestDTO;
import com.smartledger.ia.dto.MovimientoResponseDTO;
import com.smartledger.ia.model.MovimientoInventario;
import com.smartledger.ia.model.Producto;
import com.smartledger.ia.model.TipoMovimiento;
import com.smartledger.ia.model.Usuario;
import com.smartledger.ia.repository.MovimientoInventarioRepository;
import com.smartledger.ia.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class MovimientoInventarioService {

    @Autowired
    private MovimientoInventarioRepository movimientoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public MovimientoResponseDTO registrar(MovimientoRequestDTO dto, Usuario usuario) {
        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con id: " + dto.getProductoId()));

        if (dto.getTipo() == TipoMovimiento.SALIDA && producto.getStock() < dto.getCantidad()) {
            throw new IllegalStateException(
                    "Stock insuficiente. Stock actual: " + producto.getStock() + ", cantidad solicitada: " + dto.getCantidad());
        }

        int nuevoStock = dto.getTipo() == TipoMovimiento.ENTRADA
                ? producto.getStock() + dto.getCantidad()
                : producto.getStock() - dto.getCantidad();

        producto.setStock(nuevoStock);
        producto.setFechaActualizacion(LocalDateTime.now());
        productoRepository.save(producto);

        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setProducto(producto);
        movimiento.setUsuario(usuario);
        movimiento.setTipo(dto.getTipo());
        movimiento.setCantidad(dto.getCantidad());
        movimiento.setMotivo(dto.getMotivo());
        movimiento.setFecha(LocalDateTime.now());

        return convertirADTO(movimientoRepository.save(movimiento));
    }

    public List<MovimientoResponseDTO> listarTodos() {
        return movimientoRepository.findAllByOrderByFechaDesc().stream()
                .map(this::convertirADTO)
                .toList();
    }

    public List<MovimientoResponseDTO> listarPorProducto(Long productoId) {
        return movimientoRepository.findByProductoIdOrderByFechaDesc(productoId).stream()
                .map(this::convertirADTO)
                .toList();
    }

    private MovimientoResponseDTO convertirADTO(MovimientoInventario movimiento) {
        return new MovimientoResponseDTO(
                movimiento.getId(),
                movimiento.getProducto().getId(),
                movimiento.getProducto().getNombre(),
                movimiento.getTipo(),
                movimiento.getCantidad(),
                movimiento.getProducto().getStock(),
                movimiento.getMotivo(),
                movimiento.getUsuario() != null ? movimiento.getUsuario().getNombre() : "N/A",
                movimiento.getFecha()
        );
    }
}