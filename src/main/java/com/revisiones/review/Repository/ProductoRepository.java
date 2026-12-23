package com.revisiones.review.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revisiones.review.Model.Entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long>{
    
}
