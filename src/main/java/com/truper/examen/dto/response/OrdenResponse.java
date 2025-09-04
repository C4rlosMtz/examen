package com.truper.examen.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.truper.examen.dto.ProductoDTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdenResponse {

	private LocalDateTime fecha;
	private double total;
	private List<ProductoDTO> productos;

}
