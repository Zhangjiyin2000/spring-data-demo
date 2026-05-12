package com.bfs.springdatademo.service;

import com.bfs.springdatademo.domain.City;
import com.bfs.springdatademo.dto.CityDto;
import com.bfs.springdatademo.repository.CityView;
import com.bfs.springdatademo.repository.JpaDemoRepo;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JpaDemoService {
    private final JpaDemoRepo repository;

    @Transactional(readOnly = true)
    public List<City> findCitiesByCountryCode(String countryCode) {
        return repository.findByCountryCodeIgnoreCase(countryCode);
    }

    @Transactional(readOnly = true)
    public List<City> findTop3CitiesByPopulation() {
        return repository.findTop3ByOrderByPopulationDesc();
    }

    @Transactional(readOnly = true)
    public List<City> findAllCitiesThatStartWithACharacter(char c) {
        return repository.findAllCitiesThatStartWithACharacter(c);
    }

    /**
     * Option1: Use JPQL/SQL
     * @param id
     * @return string
     */
    @Transactional(readOnly = true)
    public String findNameById(Integer id) {
        return repository.findCityNameById(id);
    }

    /**
     * Option2: Use interface-based projection
     * @param id
     * @return CityView
     */
    @Transactional(readOnly = true)
    public CityView getCityViewById(Integer id) {
        return repository.findProjectedById(id);
    }

    /**
     * Option3: Use DTO (all args constructor to project)
     * @param id
     * @return
     */
    @Transactional(readOnly = true)
    public CityDto getCityDtoById(Integer id) {
        return repository.findCityDtoById(id);
    }

}
