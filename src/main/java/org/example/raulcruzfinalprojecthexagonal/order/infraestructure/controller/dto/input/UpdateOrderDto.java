package org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.input;

import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.example.raulcruzfinalprojecthexagonal.utils.Status;

@Data
public class UpdateOrderDto {
    private User user;
    private Status status;
}




