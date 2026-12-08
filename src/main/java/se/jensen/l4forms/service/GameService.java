package se.jensen.l4forms.service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import se.jensen.l4forms.form.GameForm;
import se.jensen.l4forms.model.Game;
import se.jensen.l4forms.repository.GameRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<Game> findAll() {
        return gameRepository.findAll(Sort.by("title"));
    }

    public Optional<Game> findById(Long id) {
        return gameRepository.findById(id);
    }

    public Game create(GameForm form) {
        Game game = new Game();
        copyFormToGame(form, game);
        return gameRepository.save(game);
    }

    public Optional<Game> update(Long id, GameForm form) {
        return gameRepository.findById(id).map(game -> {
            copyFormToGame(form, game);
            return gameRepository.save(game);
        });
    }

    private void copyFormToGame(GameForm form, Game game) {
        game.setTitle(form.getTitle());
        game.setGenre(form.getGenre());
        game.setPlatform(form.getPlatform());
        game.setDescription(form.getDescription());
        game.setPrice(form.getPrice());
        game.setFeatured(form.isFeatured());
    }
}
