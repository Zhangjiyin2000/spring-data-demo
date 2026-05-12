package com.bfs.springdatademo.repository;

// Projection Interface to get the partial view of the city
// a projection means “return only part of an entity/document
// instead of the whole thing
public interface CityView {
    Integer getId();
    String getName();
    Integer getPopulation();
}
