package com.smartledger.ia.service;

import com.smartledger.ia.dto.DashboardDTO;
import com.smartledger.ia.repository.CategoriaRepository;
import com.smartledger.ia.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoService productoService;

    public DashboardDTO obtenerResumen() {
        long totalProductos = productoRepository.findByActivoTrue().size();
        long totalCategorias = categoriaRepository.findByActivoTrue().size();
        var alertas = productoRepository.findProductosConStockBajo().stream()
                .map(productoService::convertirADTO)
                .toList();

        return new DashboardDTO(
        );
    }
}