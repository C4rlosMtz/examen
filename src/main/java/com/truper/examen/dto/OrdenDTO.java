package com.truper.examen.dto;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdenDTO implements Serializable {
	private static final long serialVersionUID = 2647376065166483069L;

	private long idSucursal;
	private List<ProductoDTO> productos;

}
