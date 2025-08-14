package com.beowulf.services;

import com.beowulf.model.City;
import com.beowulf.repository.CityRepository;
import com.beowulf.test.TestData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.initMocks;

public class CityServiceTest {

    private final static String ORIGIN_CITIES_FOUND = "ford";
    private final static String ORIGIN_CITIES_NOT_FOUND = "market";
    private final static String ATTRIBUTE_CITIES = "cities";

    @Mock
    private CityRepository mockCityRepository;

    @Mock
    private KafkaPublishingService mockKafkaPublishingService;

    @InjectMocks
    private CityService cityService = new CityService();

    @BeforeEach
    public void setup() {
        initMocks(this);
    }

    @Test
    public void testGetCitiesByOriginFound() {
        List<City> allCities = TestData.createCities();
        when(mockCityRepository.findAll()).thenReturn(allCities);
        Iterable<City> cities = cityService.getCities(ORIGIN_CITIES_FOUND);
        List<City> expectedCities = new ArrayList<>();
        expectedCities.add(TestData.createMadrid());
        expectedCities.add(TestData.createSevilla());
        assertEquals(expectedCities, cities, ATTRIBUTE_CITIES);
    }

    @Test
    public void testGetCitiesByOriginNotFound() {
        List<City> allCities = TestData.createCities();
        when(mockCityRepository.findAll()).thenReturn(allCities);
        Iterable<City> cities = cityService.getCities(ORIGIN_CITIES_NOT_FOUND);
        List<City> expectedCities = new ArrayList<>();
        assertEquals(expectedCities, cities, ATTRIBUTE_CITIES);
    }

}
