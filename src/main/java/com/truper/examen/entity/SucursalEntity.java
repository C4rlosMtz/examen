package com.truper.examen.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "sucursal")
public class SucursalEntity implements Serializable {
	private static final long serialVersionUID = 1337999514456394302L;

	@Id
	@Column(name = "sucursal_id")
	private long sucursalId;

	@Column(name = "nombre")
	private String nombre;

}
