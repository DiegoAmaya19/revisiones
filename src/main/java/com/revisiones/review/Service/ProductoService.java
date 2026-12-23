package com.revisiones.review.Service;

import org.springframework.stereotype.Service;

import com.revisiones.review.Model.DTOs.ProductoDTO;
import com.revisiones.review.Model.Entity.Producto;
import com.revisiones.review.Repository.CategoriaRepository;
import com.revisiones.review.Repository.ProductoRepository;

@Service
public class ProductoService {
    
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Producto createProducto(ProductoDTO entity){

        var categoriaDevuelta = categoriaRepository.findById(entity.categoria_id()).orElseThrow(
            () -> new NullPointerException()
        );

        var producto = new Producto(categoriaDevuelta, entity.nombre(), entity.precio(), entity.stock());

        return productoRepository.save(producto);

    }

}
