package org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CreateUserDto {

    @NotBlank(message = Messages.FULLNAME_NOT_NULL)
    private String fullname;

    @Email
    @NotBlank(message = Messages.EMAIL_NOT_NULL)
    private String email;

    @NotBlank(message = Messages.PASSWORD_NOT_NULL)
    private String password;
    private boolean isActive;
}


