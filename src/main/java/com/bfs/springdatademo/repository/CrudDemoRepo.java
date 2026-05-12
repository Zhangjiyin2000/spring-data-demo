package com.bfs.springdatademo.repository;

import com.bfs.springdatademo.domain.City;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.io.Serializable;

@Repository // Optional
public interface CrudDemoRepo extends CrudRepository<City, Integer> {

    City findByName(String name);
}
