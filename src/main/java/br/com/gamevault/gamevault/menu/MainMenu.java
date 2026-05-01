package br.com.gamevault.gamevault.menu;

import br.com.gamevault.gamevault.service.AiService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class MainMenu {

    private final DeveloperMenu developerMenu;
    private final GameMenu gameMenu;
    private final Scanner scanner;
    private final AiService aiService;

    public MainMenu(DeveloperMenu developerMenu, GameMenu gameMenu, AiService aiService) {
        this.developerMenu = developerMenu;
        this.gameMenu = gameMenu;
        this.aiService = aiService;
        this.scanner = new Scanner(System.in);
    }

    public void display() {
        int option = 0;

        while (option != 9) {
            printMenu();
            System.out.print("Choose an option: ");

            try {
                option = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠ Invalid option! Please enter a number.");
                continue;
            }

            switch (option) {
                case 1 -> developerMenu.registerDeveloper();
                case 2 -> gameMenu.registerGame();
                case 3 -> gameMenu.listAllGames();
                case 4 -> gameMenu.listGamesByDeveloper();
                case 5 -> gameMenu.listGamesByPlatform();
                case 6 -> developerMenu.listDevelopersBySize();
                case 7 -> developerMenu.listAllDevelopers();
                case 8 -> searchDeveloperWithAI();
                case 9 -> System.out.println("\n👾 Thanks for using GameVault! See you next time!");
                default -> System.out.println("⚠ Invalid option! Try again.");
            }
        }
    }

    private void searchDeveloperWithAI() {
        System.out.println("\n=== 🤖 AI Developer Search ===");
        System.out.print("Enter developer name to search: ");
        String developerName = scanner.nextLine().trim();

        System.out.println("\n⏳ Searching information about '" + developerName + "'...\n");

        String result = aiService.searchDeveloperInfo(developerName);

        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println(result);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    private void printMenu() {
        System.out.println("""
                
                ╔══════════════════════════════╗
                ║        🎮 GAME VAULT         ║
                ╠══════════════════════════════╣
                ║  1 - Register Developer      ║
                ║  2 - Register Game           ║
                ║  3 - List All Games          ║
                ║  4 - Games by Developer      ║
                ║  5 - Games by Platform       ║
                ║  6 - Developers by Size      ║
                ║  7 - List All Developers     ║
                ║  8 - 🤖 AI Developer Search  ║
                ║  9 - Exit                    ║
                ╚══════════════════════════════╝""");
    }
}