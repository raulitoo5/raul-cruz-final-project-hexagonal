package org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output;

import lombok.Data;

@Data
public class FullProductOutputDto {
    private String name;
    private Float price;
    private Status status;
}

