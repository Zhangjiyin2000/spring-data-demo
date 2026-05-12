package com.bfs.springdatademo.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true) // ignore unknown properties
public class Meal {
    @JsonProperty("idMeal")
    private Integer id;

    @JsonProperty("strMeal")
    private String name;
}
