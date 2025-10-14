package org.example.raulcruzfinalprojecthexagonal.country.application;

import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.CreateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.UpdateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.FullCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.SimpleCountryOutputDto;

import java.util.List;

public interface CountryService {
    CreateCountryDto save(CreateCountryDto createCountryDto);
    SimpleCountryOutputDto modifyCountry(UpdateCountryDto updateCountryDto, String id);
    FullCountryOutputDto findByCode(String id);
    List<SimpleCountryOutputDto> findAll();
    boolean deleteByCode(String code);
}

