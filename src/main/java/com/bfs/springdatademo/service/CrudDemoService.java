package com.bfs.springdatademo.service;

import com.bfs.springdatademo.domain.City;
import com.bfs.springdatademo.repository.CrudDemoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CrudDemoService {
    private final CrudDemoRepo repository;

    @Transactional(readOnly = true)
    public City findCityById(Integer id) {
        return repository.findById(id).orElse(new City());
    }
    // Start a transaction before running this method,
    // run the query inside it,
    // then close/commit the transaction after the method finishes.

    @Transactional(readOnly = true)
    public List<City> findAll() {
        List<City> cities = new ArrayList<>();
        repository.findAll().forEach(cities::add);
        return cities;
    }

    @Transactional
    public City save(City city) {
        return repository.save(city);
    }

    public City findCityByName(String name) {
        return repository.findByName(name);
    }
}
