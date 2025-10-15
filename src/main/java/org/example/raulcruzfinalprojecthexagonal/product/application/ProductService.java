package org.example.raulcruzfinalprojecthexagonal.product.application;

import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.CreateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.UpdateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.FullProductOutputDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.SimpleProductOutputDto;

import java.util.List;

public interface ProductService {
    CreateProductDto save(CreateProductDto createProductDto);
    FullProductOutputDto findById(Long id);
    List<SimpleProductOutputDto> findAll();
    SimpleProductOutputDto updateProduct(UpdateProductDto updateProductDto, Long id);
    boolean deleteById(Long id);
}


