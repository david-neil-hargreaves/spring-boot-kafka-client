package com.beowulf.services;

import com.beowulf.model.City;
import com.beowulf.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class CityService {

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private KafkaPublishingService kafkaPublishingService;

    private Iterable<City> getCities(Predicate<City> predicate) {
        Iterable<City> allCities = cityRepository.findAll();
        return StreamSupport.stream(allCities.spliterator(), false).filter(predicate::test).collect(Collectors.toList());
    }

    public Iterable<City> getCities(String origin) {
        Predicate<City> predicate = city -> city.getOrigin().equals(origin);
        kafkaPublishingService.sendMessage(origin);
        return getCities(predicate);
    }

    public Iterable<City> getCities(List<Predicate<City>> predicates) {
        Predicate combinedPredicate = null;
        for (Predicate predicate : predicates) {
            if (combinedPredicate == null) {
                combinedPredicate = predicate;
            } else {
                combinedPredicate = combinedPredicate.and(predicate);
            }
        }
        Iterable<City> allCities = cityRepository.findAll();
        return StreamSupport.stream(allCities.spliterator(), false).filter(combinedPredicate::test).collect(Collectors.toList());
    }

}
