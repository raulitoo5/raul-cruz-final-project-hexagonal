package org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzfinalprojecthexagonal.country.application.CountryServiceImpl;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.CreateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.UpdateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.FullCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.SimpleCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.product.application.ProductServiceImpl;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.CreateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input.UpdateProductDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.FullProductOutputDto;
import org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output.SimpleProductOutputDto;
import org.example.raulcruzfinalprojecthexagonal.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_PRODUCT_URL)
public class ProductController {

    @Autowired
    private ProductServiceImpl productService;

    @PostMapping
    public ResponseEntity<CreateProductDto> save (@Valid @RequestBody CreateProductDto createProductDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.save(createProductDto));
    }

    @GetMapping(Constans.GET_PRODUCT_BY_ID)
    public ResponseEntity<FullProductOutputDto> findProductById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<SimpleProductOutputDto>> findAllProducts(){
        return ResponseEntity.status(HttpStatus.OK).body(productService.findAll());
    }

    @PatchMapping(Constans.UPDATE_PRODUCT_URL)
    public ResponseEntity<SimpleProductOutputDto> modifyProduct(@Valid @RequestBody UpdateProductDto updateProductDto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productService.updateProduct(updateProductDto, id));
    }

    @DeleteMapping(Constans.DELETE_PRODUCT_BY_ID)
    public ResponseEntity<Boolean> deleteProductById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(productService.deleteById(id));
    }
}



