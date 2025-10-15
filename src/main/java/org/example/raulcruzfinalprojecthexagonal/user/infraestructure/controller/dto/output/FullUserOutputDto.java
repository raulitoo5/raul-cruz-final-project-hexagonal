package org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output;

import lombok.Data;

import java.util.Date;

@Data
public class FullUserOutputDto {
    private String fullname;
    private String email;
    private String password;
    private boolean isActive;
    private Date createdAt;
    private String countryCode;
}

