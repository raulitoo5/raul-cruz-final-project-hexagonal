package org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;

@Data
public class CreateCountryDto {
    @NotBlank(message = Messages.CODE_NOT_NULL)
    private String code;
    @NotBlank(message = Messages.NAME_NOT_NULL)
    private String name;
}

