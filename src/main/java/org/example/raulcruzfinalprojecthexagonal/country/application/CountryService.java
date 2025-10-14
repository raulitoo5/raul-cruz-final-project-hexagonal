package org.example.raulcruzfinalprojecthexagonal.country.application;

import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.CreateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.UpdateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.FullCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.SimpleCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.EntityNotFound;

import java.util.List;

public interface CountryService {
    CreateCountryDto save(CreateCountryDto createCountryDto);
    SimpleCountryOutputDto modifyCountry(UpdateCountryDto updateCountryDto, String id) throws EntityNotFound;
    FullCountryOutputDto findByCode(String id) throws EntityNotFound;
    List<SimpleCountryOutputDto> findAll();
    boolean deleteByCode(String code);
}

