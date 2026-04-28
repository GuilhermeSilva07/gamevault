package br.com.gamevault.gamevault.service;

import br.com.gamevault.gamevault.model.Game;
import br.com.gamevault.gamevault.model.enums.Genre;
import br.com.gamevault.gamevault.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public Game save(Game game) {
        return repository.save(game);
    }

    public List<Game> findAll() {
        return repository.findAllByOrderByTitleAsc();
    }

    public List<Game> findByDeveloper(String developerName) {
        return repository.findByDeveloperNameIgnoreCase(developerName);
    }

    public List<Game> findByGenre(Genre genre) {
        return repository.findByGenre(genre);
    }

    public List<Game> findByPlatform(String platform) {
        return repository.findByPlatformIgnoreCase(platform);
    }
}
