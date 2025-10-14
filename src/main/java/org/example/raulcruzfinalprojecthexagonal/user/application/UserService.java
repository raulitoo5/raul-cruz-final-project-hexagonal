package org.example.raulcruzfinalprojecthexagonal.user.application;

import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.EntityNotFound;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.CreateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.dto.input.UpdateUserD;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.FullUserOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.SimpleUserOutputDto;

import java.util.List;

public interface UserService {
    public interface UserService {
        CreateUserDto save(CreateUserDto createUserDto);
        FullUserOutputDto findById(Long id) throws EntityNotFound, IllegalArgumentException;
        List<SimpleUserOutputDto> findAll();
        SimpleUserOutputDto modifyUser(UpdateUserD updateUserD, Long id);
        boolean deleteById(Long id) throws IllegalArgumentException;
    }
}
