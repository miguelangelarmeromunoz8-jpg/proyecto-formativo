package com.smartledger.ia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoriaDTO {

    private Long id;

    @NotBlank(message = "El nombre de la categoria es obligatorio")
    @Size(max = 100, message = "El nombre no debe superar 100 caracteres")
    private String nombre;

    @Size(max = 255, message = "La descripcion no debe superar 255 caracteres")
    private String descripcion;

    private Boolean activo;

	public Object getNombre() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getDescripcion() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setId(Object id2) {
		// TODO Auto-generated method stub
		
	}

	public void setNombre(Object nombre2) {
		// TODO Auto-generated method stub
		
	}

	public void setDescripcion(Object descripcion2) {
		// TODO Auto-generated method stub
		
	}

	public void setActivo(Object activo2) {
		// TODO Auto-generated method stub
		
	}
}