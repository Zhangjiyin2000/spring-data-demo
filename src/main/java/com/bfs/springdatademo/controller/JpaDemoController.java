package com.bfs.springdatademo.controller;

import com.bfs.springdatademo.domain.City;
import com.bfs.springdatademo.dto.CityDto;
import com.bfs.springdatademo.repository.CityView;
import com.bfs.springdatademo.service.JpaDemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jpa/cities")
@RequiredArgsConstructor
public class JpaDemoController {
    private final JpaDemoService service;

    @GetMapping(params = "country")
    public List<City> findCitiesByCountryCode(@RequestParam(name = "country") String countryCode) {
        return service.findCitiesByCountryCode(countryCode);
    }

    @GetMapping(value = "/top", params = "limit")
    public List<City> findTop3CitiesByPopulation(@RequestParam(name = "limit") int limit) {
        if (limit == 3) {
            return service.findTop3CitiesByPopulation();
        }
        return null;
    }

    @GetMapping(params = "initial")
    public List<City> findAllCitiesThatStartWithACharacter(@RequestParam(name = "initial") char c) {
        return service.findAllCitiesThatStartWithACharacter(c);
    }

    /**
     * Not returning City Entity
     */
    @GetMapping("{id}/name")
    public String findNameById(@PathVariable Integer id) {
        return service.findNameById(id);
    }

    @GetMapping("/{id}/view")
    public CityView getCityView(@PathVariable Integer id) {
        return service.getCityViewById(id);
    }

    @GetMapping("/{id}/dto")
    public CityDto getCityDto(@PathVariable Integer id) {
        CityDto dto = service.getCityDtoById(id);
        return dto;
    }
}
