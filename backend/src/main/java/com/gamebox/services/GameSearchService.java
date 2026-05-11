package com.gamebox.services;

import java.util.List;
import com.gamebox.models.GameModel;
import com.gamebox.repositories.GameSearchRepository;

public class GameSearchService {

    private GameSearchRepository gameSearchRepository;

    public GameSearchService() {
        // Initialize any necessary resources, such as repositories or external API clients
        this.gameSearchRepository = new GameSearchRepository();
    }

    public List<GameModel> searchGames(String query) {
        List<GameModel> games = gameSearchRepository.searchGames(query);
        // Process the search results if necessary, e.g., filter, sort, or enrich the data
        return games;
    }
    
}
