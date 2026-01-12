package com.truper.examen.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.truper.examen.dto.OrdenDTO;
import com.truper.examen.dto.ProductoDTO;
import com.truper.examen.dto.response.OrdenResponse;
import com.truper.examen.service.OrdenService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("ordenes")
public class OrdenController {

	private final OrdenService ordenService;

	@PostMapping
	public ResponseEntity<Void> create(@RequestBody OrdenDTO ordenDTO) {
		ordenService.create(ordenDTO);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@GetMapping
	public ResponseEntity<List<OrdenResponse>> read() {
		return ResponseEntity.ok(ordenService.read());
	}

	@PutMapping
	public ResponseEntity<Void> update(@RequestBody ProductoDTO productoDTO) {
		ordenService.update(productoDTO);
		return ResponseEntity.noContent().build();
	}

}
