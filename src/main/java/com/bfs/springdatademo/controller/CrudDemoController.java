package com.bfs.springdatademo.controller;

import com.bfs.springdatademo.domain.City;
import com.bfs.springdatademo.service.CrudDemoService;
//import io.swagger.annotations.Api;
//import io.swagger.annotations.Info;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
public class CrudDemoController {
    private final CrudDemoService service;

    @GetMapping("{id}")
    public City getCityById(@PathVariable int id) {
        return service.findCityById(id);
    }

    @GetMapping
    public List<City> getAll() {
        return service.findAll();
    }

    @PostMapping
    public City save(@RequestBody City city) {
        return service.save(city);
    }

    @GetMapping("name/{name}")
    public City getCityByName(@PathVariable String name) {
        return service.findCityByName(name);
    }


}
