package com.smartledger.ia.dto;

import com.smartledger.ia.model.TipoMovimiento;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class MovimientoRequestDTO {

    @NotNull(message = "El producto es obligatorio")
    private Long productoId;

    @NotNull(message = "El tipo de movimiento es obligatorio (ENTRADA o SALIDA)")
    private TipoMovimiento tipo;

    @Positive(message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;

    private String motivo;

	public TipoMovimiento getTipo() {
		// TODO Auto-generated method stub
		return null;
	}

	public Long getProductoId() {
		// TODO Auto-generated method stub
		return null;
	}

	public int getCantidad() {
		// TODO Auto-generated method stub
		return 0;
	}

	public int getCantidad1() {
		// TODO Auto-generated method stub
		return 0;
	}

	public Object getMotivo() {
		// TODO Auto-generated method stub
		return null;
	}
}