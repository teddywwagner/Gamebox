package com.gamebox.controller;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.gamebox.models.GameModel;
import com.gamebox.services.GameSearchService;

@RestController
@RequestMapping("/games")
public class GameSearchController {
    private GameSearchService gameSearchService;

    public GameSearchController(GameSearchService gameSearchService) {
        this.gameSearchService = gameSearchService;
    }

    @GetMapping("/search")
    public List<GameModel> searchGames(String query) {
        List<GameModel> games = gameSearchService.searchGames(query);
        return games;
    }
}
