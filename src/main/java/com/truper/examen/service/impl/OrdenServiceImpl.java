package com.truper.examen.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.truper.examen.dto.OrdenDTO;
import com.truper.examen.dto.ProductoDTO;
import com.truper.examen.dto.response.OrdenResponse;
import com.truper.examen.entity.OrdenEntity;
import com.truper.examen.entity.ProductoEntity;
import com.truper.examen.repository.OrdenRepository;
import com.truper.examen.repository.ProductoRepository;
import com.truper.examen.repository.SucursalRepository;
import com.truper.examen.service.OrdenService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrdenServiceImpl implements OrdenService {

	private final SucursalRepository sucursalRepository;
	private final OrdenRepository ordenRepository;
	private final ProductoRepository productoRepository;

	@Override
	public void create(OrdenDTO ordenDTO) {

		OrdenEntity ordenSaved = ordenRepository.save(mapToEntity(ordenDTO));

		productoRepository.saveAll(mapToEntity(ordenDTO, ordenSaved));

	}

	private List<ProductoEntity> mapToEntity(OrdenDTO ordenDTO, OrdenEntity ordenSaved) {
		return ordenDTO.getProductos().stream().map(p -> mapToEntity(ordenSaved, p)).collect(Collectors.toList());
	}

	private ProductoEntity mapToEntity(OrdenEntity ordenSaved, ProductoDTO p) {
		return ProductoEntity.builder().orden(ordenSaved).codigo(p.getCodigo()).descripcion(p.getDescripcion())
				.precio(p.getPrecio()).build();
	}

	private OrdenEntity mapToEntity(OrdenDTO ordenDTO) {
		return OrdenEntity.builder().sucursal(sucursalRepository.getReferenceById(ordenDTO.getIdSucursal()))
				.fecha(LocalDateTime.now())
				.total(ordenDTO.getProductos().stream().mapToDouble(p -> p.getPrecio()).sum()).build();
	}

	@Override
	public List<OrdenResponse> read() {
		List<OrdenEntity> ordenes = ordenRepository.findAll();

		return ordenes.stream().map(o -> mapToDto(o)).collect(Collectors.toList());
	}

	private OrdenResponse mapToDto(OrdenEntity o) {
		return OrdenResponse.builder().fecha(o.getFecha()).total(o.getTotal())
				.productos(o.getProductos().stream().map(p -> mapToDto(p)).collect(Collectors.toList())).build();
	}

	private ProductoDTO mapToDto(ProductoEntity p) {
		return ProductoDTO.builder().codigo(p.getCodigo()).descripcion(p.getDescripcion()).precio(p.getPrecio())
				.build();
	}

	@Override
	public void update(ProductoDTO productoDTO) {

	}

}
