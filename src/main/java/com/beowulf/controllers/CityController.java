package com.beowulf.controllers;

import com.beowulf.exception.CityIdMismatchException;
import com.beowulf.exception.CityNotFoundException;
import com.beowulf.model.City;
import com.beowulf.repository.CityRepository;
import com.beowulf.services.CityService;
import com.beowulf.services.KafkaPublishingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private CityService cityService;

    @Autowired
    private KafkaPublishingService kafkaPublishingService;

    @GetMapping
    public Iterable findAll() {
        return cityRepository.findAll();
    }

    @GetMapping("/name/{cityName}")
    public City findByName(@PathVariable String cityName) {
        Optional<City> optionalCity = cityRepository.findByName(cityName);
        if (optionalCity.isEmpty()) {
            throw new CityNotFoundException(String.format("City with name %s not found.", cityName));
        }
        return optionalCity.get();
    }

    @GetMapping("/{id}")
    public City findOne(@PathVariable final Long id) {
        Optional<City> city = cityRepository.findById(id);
        if (city.isEmpty()) {
            throw new CityNotFoundException(String.format("City with id %s not found.", id));
        }
        return city.get();
    }

    @GetMapping("/origin/{cityOrigin}")
    public Iterable findByOrigin(@PathVariable String cityOrigin) {
        return cityService.getCities(cityOrigin);
    }

    @GetMapping("/search")
    public Iterable search(@RequestParam(name="origin") Optional<String> optionalOrigin,  @RequestParam(name="region") Optional<String> optionalRegion) {
        List<Predicate<City>> predicates = new ArrayList<>();
        StringBuilder message = new StringBuilder();
        if (optionalOrigin.isPresent()) {
            predicates.add(city -> city.getOrigin().equals(optionalOrigin.get()));
            message.append(String.format("Searching for origin %s", optionalOrigin.get()));
        }
        if (optionalRegion.isPresent()) {
            predicates.add(city -> city.getRegion().equals(optionalRegion.get()));
            if (message.length() > 0) {
                message.append(", ");
            }
            message.append(String.format("Searching for region %s.", optionalRegion.get()));
        }
        kafkaPublishingService.sendMessage(message.toString());
        return cityService.getCities(predicates);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public City create(@RequestBody City city) {
        return cityRepository.save(city);
    }

    @PutMapping("/{id}")
    public City updateCity(@RequestBody City city, @PathVariable Long id) {
        if (city.getId() != id) {
            throw new CityIdMismatchException(String.format("City with id %d does not match not found", id, city.getId()));
        }
        Optional<City> existingCity = cityRepository.findById(id);
        if (existingCity.isEmpty()) {
            throw new CityNotFoundException(String.format("City with id %s not found.", id));
        }
        return cityRepository.save(city);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        Optional<City> city = cityRepository.findById(id);
        if (city.isEmpty()) {
            throw new CityNotFoundException(String.format("City with id %s not found.", id));
        }
        cityRepository.deleteById(id);
    }

}
