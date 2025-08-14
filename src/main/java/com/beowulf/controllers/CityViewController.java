package com.beowulf.controllers;

import com.beowulf.model.City;
import com.beowulf.repository.CityRepository;
import com.beowulf.services.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/ciudades/view")
public class CityViewController {

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private CityService cityService;

    @GetMapping("/all")
    public String findAllCities(Model model) {
        List<City> cities = (List<City>) cityRepository.findAll();
        model.addAttribute("cities", cities);
        return "view-cities";
    }

}
