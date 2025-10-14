package org.example.raulcruzfinalprojecthexagonal.country.infraestructure.repository;

import org.example.raulcruzfinalprojecthexagonal.country.domain.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<Country, String> {
}

