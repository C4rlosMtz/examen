package com.truper.examen.service;

import java.util.List;

import com.truper.examen.dto.OrdenDTO;
import com.truper.examen.dto.ProductoDTO;
import com.truper.examen.dto.response.OrdenResponse;

public interface OrdenService {

	void create(OrdenDTO ordenDTO);

	List<OrdenResponse> read();

	void update(ProductoDTO productoDTO);

}
