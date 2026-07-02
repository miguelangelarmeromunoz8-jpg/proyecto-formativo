package com.smartledger.ia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "movimiento_inventario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoMovimiento tipo;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(length = 255)
    private String motivo;

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();

	public void setUsuario(Usuario usuario2) {
		// TODO Auto-generated method stub
		
	}

	public void setProducto(Producto producto2) {
		// TODO Auto-generated method stub
		
	}

	public void setTipo(TipoMovimiento tipo2) {
		// TODO Auto-generated method stub
		
	}

	public void setCantidad(int cantidad2) {
		// TODO Auto-generated method stub
		
	}

	public void setMotivo(Object motivo2) {
		// TODO Auto-generated method stub
		
	}

	public void setFecha(LocalDateTime now) {
		// TODO Auto-generated method stub
		
	}

	public Object getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public MovimientoInventario getProducto() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getTipo() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getCantidad() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getNombre() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getStock() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getMotivo() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getUsuario() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getFecha() {
		// TODO Auto-generated method stub
		return null;
	}
}