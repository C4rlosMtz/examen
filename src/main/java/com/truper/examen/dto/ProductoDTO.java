package com.truper.examen.dto;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductoDTO implements Serializable {
	private static final long serialVersionUID = 5916718981259412735L;

	private String codigo;
	private String descripcion;
	private double precio;

}
