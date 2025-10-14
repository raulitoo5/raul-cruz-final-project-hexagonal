package org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output;

import lombok.Data;
import org.example.raulcruzfinalprojecthexagonal.user.domain.User;

import java.util.List;

@Data
public class FullCountryOutputDto {
    private String code;
    private String name;
    List<User> user;
}

