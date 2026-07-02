package com.smartledger.ia.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {
    private long totalProductos;
    private long totalCategorias;
    private long productosConStockBajo;
    private BigDecimal valorTotalInventario;
    private List<ProductoDTO> alertasStock;
}