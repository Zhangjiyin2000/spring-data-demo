package com.bfs.springdatademo.controller;


import com.bfs.springdatademo.domain.Game;
import com.bfs.springdatademo.service.MongoDemoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class MongoDemoController {
    private final MongoDemoService service;

    @GetMapping(value = "/games")
    @ApiOperation(value = "Find game by title")
    public Object findGameByX(@RequestParam(required = false) Optional<String> title, @RequestParam Optional<String> category) {
        if (title.isPresent()) {
            return service.findGameByTitle(title.get());
        } else if (category.isPresent()) {
            return service.findGamesByCategory(category.get());
        }
        return service.findAllGames();
    }

    @PostMapping("/games")
    @ApiOperation(value = "Save or update game")
    public void saveOrUpdateGame(@RequestBody Game game) {
        service.saveOrUpdateGame(game);
    }
}
