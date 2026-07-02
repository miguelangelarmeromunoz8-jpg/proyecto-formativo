package com.smartledger.ia.controller;

import com.smartledger.ia.dto.MovimientoRequestDTO;
import com.smartledger.ia.dto.MovimientoResponseDTO;
import com.smartledger.ia.model.Usuario;
import com.smartledger.ia.service.MovimientoInventarioService;
import com.smartledger.ia.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movimientos")
@Tag(name = "Movimientos de Inventario", description = "Ledger de entradas y salidas de stock")
public class MovimientoInventarioController {

    @Autowired
    private MovimientoInventarioService movimientoService;

    @Autowired
    private UsuarioService usuarioService;

    @Operation(summary = "Registrar movimiento", description = "Registra una ENTRADA o SALIDA y ajusta el stock del producto")
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')")
    public ResponseEntity<?> registrar(@RequestBody @Valid MovimientoRequestDTO dto, Authentication authentication) {
        Optional<Usuario> usuarioOpt = usuarioService.buscarPorCorreo(authentication.getName());
        Usuario usuario = usuarioOpt.orElse(null);

        try {
            MovimientoResponseDTO response = movimientoService.registrar(dto, usuario);
            return ResponseEntity.ok(response);
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<MovimientoResponseDTO> listar() {
        return movimientoService.listarTodos();
    }

    @GetMapping("/producto/{productoId}")
    public List<MovimientoResponseDTO> listarPorProducto(@PathVariable Long productoId) {
        return movimientoService.listarPorProducto(productoId);
    }
}