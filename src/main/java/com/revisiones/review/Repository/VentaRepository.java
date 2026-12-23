package com.revisiones.review.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revisiones.review.Model.Entity.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long>{
    
}
