package org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output;

import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.SimpleUserOutputDto;

import java.util.List;

@Data
public class FullCountryOutputDto {
    private String code;
    private String name;
    List<SimpleUserOutputDto> users;
}

