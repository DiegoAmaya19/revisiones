package com.revisiones.review.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.revisiones.review.Model.Entity.Categoria;
import com.revisiones.review.Service.CategoriaService;

@RestController
@RequestMapping("/api")
public class CategoriaController {

    private CategoriaService categoriaService;
 
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping("/create")
    public Categoria save(@RequestBody Categoria entity){

        var entidadDevuelta = categoriaService.createCategoria(entity);

        return entidadDevuelta;

    }
    
}
