package com.bfs.springdatademo.repository;

import com.bfs.springdatademo.domain.Person;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface PersonRepository extends Repository<Person, Long> {
    // Find a list of persons by email address and lastname; email address and lastname are fields in Person.class
    List<Person> findByEmailAddressAndLastname(String emailAddress, String lastname);

    // Find a persons by either last name or first name
    List<Person> findDistinctByLastnameOrFirstname(String lastname, String firstname);

    // Find persons by last name, ignoring case sensitivity
    List<Person> findByLastnameIgnoreCase(String lastname);


    // Find persons by both last name and first name, ignoring case sensitivity for both
    List<Person> findByLastnameAndFirstnameAllIgnoreCase(String lastname, String firstname);


    // Find persons by last name and orders the results by first name in ascending order
    List<Person> findByLastnameOrderByFirstnameAsc(String lastname);

}
