package com.truper.examen.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.truper.examen.entity.ProductoEntity;

public interface ProductoRepository extends JpaRepository<ProductoEntity, Integer> {

}
