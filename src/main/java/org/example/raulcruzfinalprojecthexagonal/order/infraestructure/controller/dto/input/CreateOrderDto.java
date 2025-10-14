package org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input;

import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;

@Data
public class CreateOrderDto {
    private User user;
    private Status status;
}

