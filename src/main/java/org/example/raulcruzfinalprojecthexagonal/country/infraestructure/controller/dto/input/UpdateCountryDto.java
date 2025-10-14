package org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;

import java.util.List;

@Data
public class UpdateCountryDto {
    @NotBlank(message = Messages.CODE_NOT_NULL)
    private String code;
    private String name;
    List<User> users;
}
