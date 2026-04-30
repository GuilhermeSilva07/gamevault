package br.com.gamevault.gamevault.menu;

import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class MainMenu {

    private final DeveloperMenu developerMenu;
    private final GameMenu gameMenu;
    private final Scanner scanner;

    public MainMenu(DeveloperMenu developerMenu, GameMenu gameMenu) {
        this.developerMenu = developerMenu;
        this.gameMenu = gameMenu;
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
                case 8 -> developerMenu.deleteDeveloper();
                case 9 -> System.out.println("\n👾 Thanks for using GameVault! See you next time!");
                default -> System.out.println("⚠ Invalid option! Try again.");
            }
        }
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
            ║  8 - Delete Developer        ║
            ║  9 - Exit                    ║
            ╚══════════════════════════════╝""");
    }
}