package com.bfs.springdatademo.service;

import com.bfs.springdatademo.domain.Game;
import com.bfs.springdatademo.repository.MongoDemoRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MongoDemoService {
    private final MongoDemoRepo repository;

    public Game findGameByTitle(String title) {
//        return repository.findGameByTitle(title).orElse(new Game());
        return repository.findGameByTitleIgnoreCase(title).orElse(new Game());
    }

    public List<Game> findAllGames() {
        return repository.findAll();
    }

    public List<Game> findGamesByCategory(String category) {
        return repository.findGamesByCategory(category);
    }

    public void saveOrUpdateGame(Game game) {
        repository.save(game);
    }
}
