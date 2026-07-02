package com.smartledger.ia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductoDTO {

    private Long id;

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String nombre;

    private String descripcion;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a 0")
    private BigDecimal precio;

    @PositiveOrZero(message = "El stock no puede ser negativo")
    private Integer stock;

    @PositiveOrZero(message = "El stock minimo no puede ser negativo")
    private Integer stockMinimo;

    @NotNull(message = "La categoria es obligatoria")
    private Long categoriaId;

    private String categoriaNombre;
    private Boolean activo;
    private Boolean stockBajo;
}