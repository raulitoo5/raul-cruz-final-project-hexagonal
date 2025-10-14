package org.example.raulcruzfinalprojecthexagonal.order.infraestructure.controller.dto.output;

import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.example.raulcruzfinalprojecthexagonal.utils.Status;

@Data
public class OrderOutputDto {
    private User user;
    private Status status;
}


