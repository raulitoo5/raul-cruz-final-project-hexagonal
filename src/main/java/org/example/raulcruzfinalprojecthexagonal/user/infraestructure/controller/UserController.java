package org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller;

import jakarta.validation.Valid;
import org.apache.tomcat.util.http.parser.HttpParser;
import org.example.raulcruzfinalprojecthexagonal.user.application.UserServiceImpl;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.CreateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.input.UpdateUserDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.FullUserOutputDto;
import org.example.raulcruzfinalprojecthexagonal.user.infraestructure.controller.dto.output.SimpleUserOutputDto;
import org.example.raulcruzfinalprojecthexagonal.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_USER_URL)
public class UserController {
    @Autowired
    private UserServiceImpl userService;

    @PostMapping
    public ResponseEntity<CreateUserDto> save (@Valid @RequestBody CreateUserDto createUserDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.save(createUserDto));
    }

    @GetMapping(Constans.GET_USER_BY_ID)
    public ResponseEntity<FullUserOutputDto> findById (@PathVariable Long id){
        FullUserOutputDto user = userService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @GetMapping
    public ResponseEntity<List<SimpleUserOutputDto>> findAll (){
        return ResponseEntity.status(HttpStatus.OK).body(userService.findAll());
    }

    @PatchMapping(Constans.UPDATE_USER_URL)
    public ResponseEntity<SimpleUserOutputDto> modifyUser (@Valid @RequestBody UpdateUserDto updateUserDto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.modifyUser(updateUserDto, id));
    }

    @DeleteMapping(Constans.DELETE_USER_BY_ID)
    public ResponseEntity<Boolean> deleteById (@PathVariable Long id){
        userService.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(true);
    }

    @PatchMapping(Constans.ASSIGN_COUNTRY)
    public ResponseEntity<FullUserOutputDto> assignCountry (@PathVariable Long userId, @RequestParam String countryCode){
        return ResponseEntity.status(HttpStatus.OK).body(userService.assignCountry(userId, countryCode));
    }
}

