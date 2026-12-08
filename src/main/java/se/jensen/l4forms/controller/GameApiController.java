package se.jensen.l4forms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.jensen.l4forms.model.Game;
import se.jensen.l4forms.service.GameService;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameApiController {

    private final GameService gameService;

    public GameApiController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<Game> getAllGames() {
        return gameService.findAll();
    }
}
