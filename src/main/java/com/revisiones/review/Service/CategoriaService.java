package com.revisiones.review.Service;

import org.springframework.stereotype.Service;

import com.revisiones.review.Model.Entity.Categoria;
import com.revisiones.review.Repository.CategoriaRepository;

@Service
public class CategoriaService {
    
    private CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    // CRUD

    // 1. Create
    public Categoria createCategoria(Categoria entity){

        var categoriaDevuelta = categoriaRepository.save(entity);

        return categoriaDevuelta;

    }

}
