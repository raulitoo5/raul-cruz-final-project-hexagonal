package org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.output;

import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.utils.Status;

@Data
public class SimpleProductOutputDto {
    private String name;
    private Float price;
    private Status status;
}

