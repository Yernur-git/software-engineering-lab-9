package org.example.softwareengineeringlab9.controllers;

import org.example.softwareengineeringlab9.entities.Country;
import org.example.softwareengineeringlab9.repositories.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CountryRestController {

    private final CountryRepository countryRepository;

    @GetMapping("/countries")
    public List<Country> getCountries() {
        return countryRepository.findAll();
    }
}

