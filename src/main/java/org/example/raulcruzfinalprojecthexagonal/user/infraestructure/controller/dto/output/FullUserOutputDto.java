package org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output;

import org.example.raulcruzfinalprojecthexagonal.country.domain.Country;

import java.util.Date;

public class FullUserOutputDto {
    private String fullname;
    private String email;
    private String password;
    private boolean isActive;
    private Date createdAt;
    private String countryCode;
}

