package org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller;

import jakarta.validation.Valid;
import org.example.raulcruzfinalprojecthexagonal.country.application.CountryServiceImpl;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.CreateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.UpdateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.FullCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.SimpleCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.utils.Constans;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Constans.BASE_COUNTRY_URL)
public class CountryController {
    @Autowired
    private CountryServiceImpl countryService;

    @PostMapping
    public ResponseEntity<CreateCountryDto> save (@Valid @RequestBody CreateCountryDto createCountryDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(countryService.save(createCountryDto));
    }

    @GetMapping(Constans.GET_COUNTRY_BY_ID)
    public ResponseEntity<FullCountryOutputDto> findById (@PathVariable String code){
        return ResponseEntity.status(HttpStatus.OK).body(countryService.findByCode(code));
    }

    @GetMapping
    public ResponseEntity<List<SimpleCountryOutputDto>> findAll (){
        return ResponseEntity.status(HttpStatus.OK).body(countryService.findAll());
    }

    @PatchMapping(Constans.UPDATE_COUNTRY_URL)
    public ResponseEntity<FullCountryOutputDto> modifyCountry(@Valid @RequestBody UpdateCountryDto updateCountryDto, String code){
        return ResponseEntity.status(HttpStatus.OK).body(countryService.modifyCountry(updateCountryDto, code));
    }

    @DeleteMapping(Constans.DELETE_COUNTRY_BY_ID)
    public ResponseEntity<Void> deleteById (@PathVariable String code){
        countryService.deleteByCode(code);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}


