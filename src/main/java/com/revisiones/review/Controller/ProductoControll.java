package com.revisiones.review.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.revisiones.review.Model.DTOs.ProductoDTO;
import com.revisiones.review.Model.Entity.Producto;
import com.revisiones.review.Service.ProductoService;

@RestController
@RequestMapping("/api/product")
public class ProductoControll {
    
    private final ProductoService productoService;

    public ProductoControll(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping("/create")
    public Producto save(@RequestBody ProductoDTO entity){

        return productoService.createProducto(entity);

    }

}
