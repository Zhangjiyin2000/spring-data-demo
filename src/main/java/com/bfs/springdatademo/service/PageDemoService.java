package com.bfs.springdatademo.service;

import com.bfs.springdatademo.domain.City;
import com.bfs.springdatademo.repository.PageDemoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PageDemoService {
    private final PageDemoRepo repository;

    @Transactional(readOnly = true)
    public List<City> findCitiesByPage(int page, int size) {
        return repository.findAll(PageRequest.of(page, size)).getContent();
    }

    @Transactional(readOnly = true)
    public List<City> findCitiesBySlice(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Slice<City> citySlice = repository.findBy(pageable);

        if (citySlice.hasContent()) {
            return citySlice.getContent();
        } else {
            return Collections.emptyList();  // Return an empty list if no content
        }
    }
}
