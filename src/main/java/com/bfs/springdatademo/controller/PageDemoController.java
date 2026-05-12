package com.bfs.springdatademo.controller;

import com.bfs.springdatademo.domain.City;
import com.bfs.springdatademo.service.PageDemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.websocket.server.PathParam;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/paging/cities")
public class PageDemoController {
    private final PageDemoService service;

    //pagination is 0-based
    @GetMapping("page")
    public List<City> findThreeCitiesByPage(@RequestParam int index) {
        return service.findCitiesByPage(index, 5);
    }

    @GetMapping("slice")
    public List<City> findThreeCitiesBySlice(@RequestParam int index) {
        return service.findCitiesBySlice(index, 5);
    }
}
