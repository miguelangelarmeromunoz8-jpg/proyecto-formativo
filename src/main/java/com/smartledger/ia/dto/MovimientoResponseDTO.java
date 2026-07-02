package com.smartledger.ia.dto;

import com.smartledger.ia.model.TipoMovimiento;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoResponseDTO {
    private Long id;
    private Long productoId;
    private String productoNombre;
    private TipoMovimiento tipo;
    private Integer cantidad;
    private Integer stockResultante;
    private String motivo;
    private String usuarioNombre;
    private LocalDateTime fecha;
}