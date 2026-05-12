package com.bfs.springdatademo.controller;

import com.bfs.springdatademo.domain.Meal;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

// External API: https://www.themealdb.com/api.php
@RestController
@RequiredArgsConstructor
@RequestMapping("/meals")
public class MealController {

    private final RestTemplate restTemplate;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    static class MealRequest {
        @JsonProperty("meals")
        private List<Meal> mealList;
    }

    @GetMapping("/random")
    public Meal getRandomMeal() {
        String requestURL = "https://www.themealdb.com/api/json/v1/1/random.php";
        MealRequest mealRequest = restTemplate.getForObject(requestURL, MealRequest.class);

        /**Alternative way to use exchange() method*/
//        ResponseEntity<MealRequest> resp =
//                restTemplate.exchange(requestURL, HttpMethod.GET,null, MealRequest.class);
//        MealRequest mealRequest = resp.getBody();
        if (mealRequest == null) {
            throw new RuntimeException("meal request returns null");
        }
        return mealRequest.getMealList().get(0);
    }

    @GetMapping
    public List<Meal> getMealsByCategory(@RequestParam String category) {
        String requestURL = "https://www.themealdb.com/api/json/v1/1/filter.php?c=" + category;
        MealRequest mealRequest = restTemplate.getForObject(requestURL, MealRequest.class);
        if (mealRequest == null) {
            throw new RuntimeException("meal request returns null");
        }
        return mealRequest.getMealList();
    }
}
