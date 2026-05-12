package com.bfs.springdatademo.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CityDto {
    private Integer id;
    private String name;
    private Integer population;
}
