package com.beowulf.test;

import com.beowulf.configuration.SecurityConfiguration;
import com.beowulf.model.City;

import com.beowulf.SpringBootKafkaClientApplication;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphabetic;
import static org.apache.commons.lang3.RandomStringUtils.randomNumeric;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = {SpringBootKafkaClientApplication.class, SecurityConfiguration.class})
public class SpringBootBootstrapLiveTest {

    @LocalServerPort
    private int port;
    private String API_ROOT;

    @BeforeEach
    public void setUp() {
        API_ROOT = "http://localhost:" + port + "/api/cities";
        RestAssured.port = port;
    }

    private City createRandomCity() {
        final City city = new City();
        city.setName(randomAlphabetic(10));
        city.setOrigin(randomAlphabetic(15));
        city.setPopulation(1000000);
        city.setRegion(randomAlphabetic(8));
        return city;
    }

    private String createCityAsUri(City city) {
        final Response response = RestAssured.given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(city)
                .post(API_ROOT);
        return API_ROOT + "/" + response.jsonPath().get("id");
    }

    @Test
    public void whenGetAllCities_thenOK() {
        Response response = RestAssured.get(API_ROOT);
        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
    }

    @Test
    public void whenGetCitiesByName_thenOK() {
        City city = createRandomCity();
        createCityAsUri(city);
        Response response = RestAssured.get(
                API_ROOT + "/name/" + city.getName());

        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
        assertTrue(response.as(City.class).getName().equals(city.getName()));
    }

    @Test
    public void whenGetCreatedCityById_thenOK() {
        City city = createRandomCity();
        String location = createCityAsUri(city);
        Response response = RestAssured.get(location);

        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
        assertEquals(city.getName(), response.jsonPath()
                .get("name"));
    }

    @Test
    public void whenGetNotExistCityById_thenNotFound() {
        Response response = RestAssured.get(API_ROOT + "/" + randomNumeric(4));

        assertEquals(HttpStatus.NOT_FOUND.value(), response.getStatusCode());
    }

    @Test
    public void whenCreateNewCity_thenCreated() {
        City city = createRandomCity();
        Response response = RestAssured.given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(city)
                .post(API_ROOT);

        assertEquals(HttpStatus.CREATED.value(), response.getStatusCode());
    }

    @Test
    public void whenInvalidCity_thenError() {
        City city = createRandomCity();
        city.setOrigin(null);
        Response response = RestAssured.given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(city)
                .post(API_ROOT);

        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatusCode());
    }

    @Test
    public void whenUpdateCreatedCity_thenUpdated() {
        City city = createRandomCity();
        String location = createCityAsUri(city);
        city.setId(Long.parseLong(location.split("api/cities/")[1]));
        city.setOrigin("newOrigin");
        Response response = RestAssured.given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(city)
                .put(location);

        assertEquals(HttpStatus.OK.value(), response.getStatusCode());

        response = RestAssured.get(location);

        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
        assertEquals("newOrigin", response.jsonPath()
                .get("origin"));
    }

    @Test
    public void whenDeleteCreatedCity_thenOk() {
        City city = createRandomCity();
        String location = createCityAsUri(city);
        Response response = RestAssured.delete(location);

        assertEquals(HttpStatus.OK.value(), response.getStatusCode());

        response = RestAssured.get(location);
        assertEquals(HttpStatus.NOT_FOUND.value(), response.getStatusCode());
    }
}
