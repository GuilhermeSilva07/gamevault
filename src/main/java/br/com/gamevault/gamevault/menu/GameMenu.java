package br.com.gamevault.gamevault.menu;


import br.com.gamevault.gamevault.model.Developer;
import br.com.gamevault.gamevault.model.Game;
import br.com.gamevault.gamevault.model.enums.Genre;
import br.com.gamevault.gamevault.service.GameService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class GameMenu {

    private final GameService gameService;
    private final DeveloperMenu developerMenu;
    private final Scanner scanner;

    public GameMenu(GameService gameService, DeveloperMenu developerMenu) {
        this.gameService = gameService;
        this.developerMenu = developerMenu;
        this.scanner = new Scanner(System.in);
    }

    public void registerGame() {
        System.out.println("\n=== Register Game ===");

        Optional<Developer> developer = developerMenu.selectDeveloper();
        if (developer.isEmpty()) return;

        System.out.print("Game title: ");
        String title = scanner.nextLine().trim();

        Genre genre = selectGenre();
        if (genre == null) return;

        System.out.print("Platform (PC, PlayStation, Xbox, Nintendo): ");
        String platform = scanner.nextLine().trim();

        System.out.print("Release year: ");
        Integer releaseYear = Integer.parseInt(scanner.nextLine().trim());

        Game game = new Game(title, genre, platform, releaseYear, developer.get());
        gameService.save(game);
        System.out.println("✓ Game '" + title + "' registered successfully!");
    }

    public void listAllGames() {
        System.out.println("\n=== All Games ===");

        List<Game> games = gameService.findAll();

        if (games.isEmpty()) {
            System.out.println("No games registered yet.");
            return;
        }

        games.forEach(g -> System.out.printf(
                "► %-35s | %-12s | %-15s | %d | %s%n",
                g.getTitle(), g.getGenre().getLabel(),
                g.getPlatform(), g.getReleaseYear(),
                g.getDeveloper().getName()
        ));
    }

    public void listGamesByDeveloper() {
        System.out.println("\n=== Games by Developer ===");

        Optional<Developer> developer = developerMenu.selectDeveloper();
        if (developer.isEmpty()) return;

        List<Game> games = gameService.findByDeveloper(developer.get().getName());

        if (games.isEmpty()) {
            System.out.println("No games found for developer: " + developer.get().getName());
            return;
        }

        System.out.println("\n--- Games by " + developer.get().getName() + " ---");
        games.forEach(g -> System.out.printf(
                "► %-35s | %-12s | %-15s | %d%n",
                g.getTitle(), g.getGenre().getLabel(),
                g.getPlatform(), g.getReleaseYear()
        ));
    }

    public void listGamesByPlatform() {
        System.out.println("\n=== Games by Platform ===");

        System.out.print("Platform (PC, PlayStation, Xbox, Nintendo): ");
        String platform = scanner.nextLine().trim();

        List<Game> games = gameService.findByPlatform(platform);

        if (games.isEmpty()) {
            System.out.println("No games found for platform: " + platform);
            return;
        }

        games.forEach(g -> System.out.printf(
                "► %-35s | %-12s | %d | %s%n",
                g.getTitle(), g.getGenre().getLabel(),
                g.getReleaseYear(), g.getDeveloper().getName()
        ));
    }

    private Genre selectGenre() {
        System.out.println("Genre:");
        System.out.println("  1 - Action");
        System.out.println("  2 - RPG");
        System.out.println("  3 - Strategy");
        System.out.println("  4 - Sports");
        System.out.println("  5 - Horror");
        System.out.println("  6 - Adventure");
        System.out.println("  7 - Simulation");
        System.out.println("  8 - Fighting");
        System.out.print("Choose: ");

        String option = scanner.nextLine().trim();

        return switch (option) {
            case "1" -> Genre.ACTION;
            case "2" -> Genre.RPG;
            case "3" -> Genre.STRATEGY;
            case "4" -> Genre.SPORTS;
            case "5" -> Genre.HORROR;
            case "6" -> Genre.ADVENTURE;
            case "7" -> Genre.SIMULATION;
            case "8" -> Genre.FIGHTING;
            default -> {
                System.out.println("⚠ Invalid option!");
                yield null;
            }
        };
    }
}