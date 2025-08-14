package com.beowulf.controllers;

import com.beowulf.exception.CityNotFoundException;
import com.beowulf.model.City;
import com.beowulf.repository.CityRepository;
import com.beowulf.services.CityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.initMocks;

public class CityControllerTest {

    private final static String CITY_NAME_NOT_FOUND = "Cadiz";
    private final static Long ID_NOT_FOUND = 666L;

    @Mock
    private CityRepository mockCityRepository;

    @InjectMocks
    private CityController cityController = new CityController();

    @BeforeEach
    public void setup() {
        initMocks(this);
    }

    @Test
    public void testFindByNameNotFound() {
        when(mockCityRepository.findByName(CITY_NAME_NOT_FOUND)).thenReturn(Optional.empty());
        CityNotFoundException actualException = assertThrows(
                CityNotFoundException.class,
                () -> cityController.findByName(CITY_NAME_NOT_FOUND)
        );
        assertTrue(actualException.getMessage().equals(String.format("City with name %s not found.", CITY_NAME_NOT_FOUND)));
    }

    @Test
    public void testFindOneNotFound() {
        when(mockCityRepository.findById(ID_NOT_FOUND)).thenReturn(Optional.empty());
        CityNotFoundException actualException = assertThrows(
                CityNotFoundException.class,
                () -> cityController.findOne(ID_NOT_FOUND)
        );
        assertTrue(actualException.getMessage().equals(String.format("City with id %s not found.", ID_NOT_FOUND)));
    }

}
