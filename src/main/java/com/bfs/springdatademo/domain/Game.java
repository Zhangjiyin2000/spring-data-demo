package com.bfs.springdatademo.domain;


//import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "games")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Game {
    @Id
    private String id;

    private String title;

    private String category;

    private List<Award> awards = new ArrayList<>();

    private String isActive;

//    private Double price;

}
