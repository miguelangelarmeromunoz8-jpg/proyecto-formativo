package com.smartledger.ia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categoria")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100, unique = true)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    @Column(nullable = false)
    private Boolean activo = true;

	public void setNombre(Object nombre2) {
		// TODO Auto-generated method stub
		
	}

	public void setDescripcion(Object descripcion2) {
		// TODO Auto-generated method stub
		
	}

	public void setActivo(boolean b) {
		// TODO Auto-generated method stub
		
	}

	public Object getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getNombre() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getDescripcion() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getActivo() {
		// TODO Auto-generated method stub
		return null;
	}
}