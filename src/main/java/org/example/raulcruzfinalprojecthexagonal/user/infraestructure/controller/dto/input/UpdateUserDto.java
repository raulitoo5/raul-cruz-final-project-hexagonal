package org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UpdateUserDto {
    private String fullname;
    private String email;
    private String password;
    private boolean isActive;
    private String countryCode;
}


