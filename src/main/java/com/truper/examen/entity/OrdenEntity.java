package com.truper.examen.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "orden")
public class OrdenEntity implements Serializable {
	private static final long serialVersionUID = -1207312954969066875L;

	@Id
	@Column(name = "orden_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long ordenId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sucursal_id")
	private SucursalEntity sucursal;

	@Column(name = "fecha")
	private LocalDateTime fecha;

	@Column(name = "total")
	private double total;

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "orden")
	private List<ProductoEntity> productos;

}
