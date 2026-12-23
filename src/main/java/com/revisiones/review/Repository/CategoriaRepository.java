package com.revisiones.review.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revisiones.review.Model.Entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
    
}
