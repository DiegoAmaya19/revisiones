package com.revisiones.review.Model.DTOs;

public record ProductoDTO(

        Long categoria_id,

        String nombre,

        double precio,

        int stock

) {

}
