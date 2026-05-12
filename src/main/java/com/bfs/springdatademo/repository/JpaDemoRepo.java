package com.bfs.springdatademo.repository;

import com.bfs.springdatademo.domain.City;
import com.bfs.springdatademo.dto.CityDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JpaDemoRepo extends JpaRepository<City, Integer> {


    List<City> findByCountryCodeIgnoreCase(String countryCode);

    List<City> findTop3ByOrderByPopulationDesc(); // SELECT * FROM City ORDER BY Population DESC LIMIT 3

    @Query("FROM City c WHERE c.name LIKE CONCAT(:c, '%')") // jpql
    List<City> findAllCitiesThatStartWithACharacter(char c);

    /**
     * How to parse partial data or DTOs using Spring Data JPA?
     *
     * A method like `String findNameById(Integer id)` will NOT work by default,
     * because Spring Data will try to parse "Name" as the property being queried.
     * So Spring Data thinks you want to find City where name = id, which is invalid
     *
     * Instead, we use JPQL/SQL, DTO projections, or interface-based projections.
     */
    //String findNameById(Integer id);

    /**
     * Option1: JPQL or Native SQL Query:
     * Use @Query(JPQL/SQL) to fetch a simple property
     */
    @Query("SELECT c.name FROM City c WHERE c.id = ?1")
    String findCityNameById(Integer id);

    /**
     * Option2: Interface-based Projection
     * Define a projection interface with only the necessary getters for that entity
     */
    CityView findProjectedById(Integer id);

    /**
     * Option3: DTO Projection
     * Define a DTO class and directly fetch data and project to DTO
     */
    @Query("select new com.bfs.springdatademo.dto.CityDto(c.id, c.name, c.population) from City c where c.id = :id")
    CityDto findCityDtoById(Integer id);


}

