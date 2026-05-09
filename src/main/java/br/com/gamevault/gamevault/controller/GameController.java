package br.com.gamevault.gamevault.controller;

import br.com.gamevault.gamevault.dto.GameRequestDTO;
import br.com.gamevault.gamevault.dto.GameResponseDTO;
import br.com.gamevault.gamevault.model.Developer;
import br.com.gamevault.gamevault.model.Game;
import br.com.gamevault.gamevault.model.enums.Genre;
import br.com.gamevault.gamevault.service.DeveloperService;
import br.com.gamevault.gamevault.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "http://localhost:3000")
public class GameController {

    private final GameService gameService;
    private final DeveloperService developerService;

    public GameController(GameService gameService, DeveloperService developerService) {
        this.gameService = gameService;
        this.developerService = developerService;
    }

    @GetMapping
    public ResponseEntity<List<GameResponseDTO>> findAll() {
        List<GameResponseDTO> games = gameService.findAll()
                .stream()
                .map(GameResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(games);
    }

    @GetMapping("/developer/{developerName}")
    public ResponseEntity<List<GameResponseDTO>> findByDeveloper(@PathVariable String developerName) {
        List<GameResponseDTO> games = gameService.findByDeveloper(developerName)
                .stream()
                .map(GameResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(games);
    }

    @GetMapping("/platform/{platform}")
    public ResponseEntity<List<GameResponseDTO>> findByPlatform(@PathVariable String platform) {
        List<GameResponseDTO> games = gameService.findByPlatform(platform)
                .stream()
                .map(GameResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(games);
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody GameRequestDTO dto) {
        Optional<Developer> developer = developerService.findByName(dto.developerName());

        if (developer.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Developer '" + dto.developerName() + "' not found!");
        }

        try {
            Genre genre = Genre.valueOf(dto.genre().toUpperCase());
            Game game = new Game(dto.title(), genre, dto.platform(),
                    dto.releaseYear(), developer.get());
            Game saved = gameService.save(game);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(GameResponseDTO.fromEntity(saved));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Invalid genre: " + dto.genre());
        }
    }
}