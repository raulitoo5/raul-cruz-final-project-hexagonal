package org.example.raulcruzfinalprojecthexagonal.product.infraestructure.controller.dto.input;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input.UpdateOrderDto;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;
import org.example.raulcruzfinalprojecthexagonal.utils.Status;

import java.util.List;

@Data
public class UpdateProductDto {

    @NotNull(message = Messages.ID_NOT_NULL)
    private Long id;
    private String name;

    @Positive(message = Messages.POSITIVE_PRICE)
    private Float price;
    private Status status;
    private List<UpdateOrderDto> orders;
}

