package com.bfs.springdatademo.repository;

import com.bfs.springdatademo.domain.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PageDemoRepo extends PagingAndSortingRepository<City, Integer> {
    Slice<City> findBy(Pageable pageable);

}
