package org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;
import org.example.raulcruzfinalprojecthexagonal.utils.Status;

@Data
public class CreateProductDto {

    @NotBlank(message = Messages.NAME_NOT_NULL)
    private String name;

    @Positive(message = Messages.POSITIVE_PRICE)
    @NotNull(message = Messages.PRICE_NOT_NULL)
    private Float price;

    @NotNull(message = Messages.STATUS_NOT_NULL)
    private Status status;
}
