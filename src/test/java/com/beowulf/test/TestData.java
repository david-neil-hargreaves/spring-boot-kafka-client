package com.beowulf.test;

import java.util.ArrayList;
import java.util.List;

import com.beowulf.model.City;

/**
 * 
 * Test data for the cities application.
 *
 */
public class TestData {

	public static final String MESSAGE = "message";
	public static final String ERROR = "error";
	public static final List<String> ERRORS = new ArrayList<>();

	static {
		ERRORS.add(ERROR);
	}
	
	public static final String CONSTRAINT_VIOLATION_MESSAGE = "constraint violation message";

	public static final Long MADRID_ID = 555L;
	public static final String MADRID_NAME = "Madrid";
	public static final String MADRID_ORIGIN = "ford";
	public static final Integer MADRID_POPULATION = 3416771;
	public static final String MADRID_REGION = "Madrid";

	public static final Long TOLEDO_ID = 666L;
	public static final String TOLEDO_NAME = "Toledo";
	public static final String TOLEDO_ORIGIN = "government";
	public static final Integer TOLEDO_POPULATION = 86526;
	public static final String TOLEDO_REGION = "Castilla-La Mancha";

	public static final Long HUELVA_ID = 777L;
	public static final String HUELVA_NAME = "Huelva";
	public static final String HUELVA_ORIGIN = "mining";
	public static final Integer HUELVA_POPULATION = 143290;
	public static final String HUELVA_REGION = "Andalucía";

	public static final Long SEVILLA_ID = 888L;
	public static final String SEVILLA_NAME = "Sevilla";
	public static final String SEVILLA_ORIGIN = "ford";
	public static final Integer SEVILLA_POPULATION = 687488;
	public static final String SEVILLA_REGION = "Andalucía";

	public static City createMadrid() {
		return City.builder().id(MADRID_ID).name(MADRID_NAME).origin(MADRID_ORIGIN).population(MADRID_POPULATION).region(MADRID_REGION).build();
	}

	public static City createToledo() {
		return City.builder().id(TOLEDO_ID).name(TOLEDO_NAME).origin(TOLEDO_ORIGIN).population(TOLEDO_POPULATION).region(TOLEDO_REGION).build();
	}

	public static City createHuelva() {
		return City.builder().id(HUELVA_ID).name(HUELVA_NAME).origin(HUELVA_ORIGIN).population(HUELVA_POPULATION).region(HUELVA_REGION).build();
	}

	public static City createSevilla() {
		return City.builder().id(SEVILLA_ID).name(SEVILLA_NAME).origin(SEVILLA_ORIGIN).population(SEVILLA_POPULATION).region(SEVILLA_REGION).build();
	}

	public static List<City> createCities() {
		List<City> cities = new ArrayList<>();
		cities.add(createMadrid());
		cities.add(createToledo());
		cities.add(createHuelva());
		cities.add(createSevilla());
		return cities;
	}

}
