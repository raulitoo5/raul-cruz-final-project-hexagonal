package org.example.raulcruzfinalprojecthexagonal.country.application;

import org.example.raulcruzfinalprojecthexagonal.country.domain.Country;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.CreateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.input.UpdateCountryDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.FullCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.controller.dto.output.SimpleCountryOutputDto;
import org.example.raulcruzfinalprojecthexagonal.country.infraestructure.repository.CountryRepository;
import org.example.raulcruzfinalprojecthexagonal.exception.exceptions.EntityNotFound;
import org.example.raulcruzfinalprojecthexagonal.utils.Messages;
import org.example.raulcruzfinalprojecthexagonal.utils.mapper.GlobalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CountryServiceImpl implements CountryService {

    @Autowired
    private CountryRepository countryRepository;

    @Autowired
    private GlobalMapper globalMapper;

    @Override
    @Transactional
    public CreateCountryDto save(CreateCountryDto createCountryDto) {
        countryRepository.save(globalMapper.createCountryDtoToCountry(createCountryDto));
        return createCountryDto;
    }

    @Override
    @Transactional
    public SimpleCountryOutputDto modifyCountry(UpdateCountryDto updateCountryDto, String id) throws EntityNotFound {

        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFound(Messages.COUNTRY_NOT_FOUND));

        globalMapper.updateCountry(country, updateCountryDto);

        return globalMapper.countryToSimpleCountryOutputDto(country);
    }

    @Override
    @Transactional(readOnly = true)
    public FullCountryOutputDto findByCode(String code) {
        Country country = countryRepository.findById(code)
                .orElseThrow(() -> new EntityNotFound(Messages.COUNTRY_NOT_FOUND));

        return globalMapper.countryToFullCountryOutputDto(country);
    }

    @Override
    public List<SimpleCountryOutputDto> findAll() {
        List<Country> countries = countryRepository.findAll();
        return countries.stream().map(country -> globalMapper.countryToSimpleCountryOutputDto(country)).toList();
    }

    @Override
    public boolean deleteByCode(String code) {
        if(!countryRepository.existsById(code)){
            throw new EntityNotFound(Messages.COUNTRY_NOT_FOUND);
        }

        countryRepository.deleteById(code);
        return true;
    }
}

