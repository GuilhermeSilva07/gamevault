package br.com.gamevault.gamevault.menu;

import br.com.gamevault.gamevault.model.Developer;
import br.com.gamevault.gamevault.model.enums.DeveloperSize;
import br.com.gamevault.gamevault.service.DeveloperService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
@Component
public class DeveloperMenu {

    private final DeveloperService developerService;
    private final Scanner scanner;

    public DeveloperMenu(DeveloperService developerService){
        this.developerService = developerService;
        this.scanner = new Scanner(System.in);
    }

    public void registerDeveloper(){
        System.out.println("\n=== Register Developer ===");

        System.out.print("Developer name: ");
        String name = scanner.nextLine().trim();

        if (developerService.existsByName(name)){
            System.out.println("⚠ Developer '" + name + "' already exists!");
            return;
        }

        System.out.println("Country: ");
        String country = scanner.nextLine().trim();

        DeveloperSize size = selectDeveloperSize();
        if (size == null) return;

        Developer developer = new Developer(name, country, size);
        developerService.save(developer);
        System.out.println("✓ Developer '" + name + "' registered successfully!");
    }

    public void listDevelopersBySize(){
        System.out.println("\n=== List Developers by Size ===");

        DeveloperSize size = selectDeveloperSize();
        if (size == null) return;

        List<Developer> developers = developerService.findBySize(size);

        if (developers.isEmpty()){
            System.out.println("No developers found for size: " + size.getLabel());
            return;
        }

        System.out.println("\n--- " + size.getLabel() + " Developers ---");
        developers.forEach(d -> System.out.printf("► %-30s | %s%n", d.getName(), d.getCountry()));
    }

    public void listAllDevelopers() {
        System.out.println("\n=== All Developers ===");

        List<Developer> developers = developerService.findAll();

        if (developers.isEmpty()) {
            System.out.println("No developers registered yet.");
            return;
        }

        developers.forEach(d -> System.out.printf(
                "► %-30s | %-15s | %s%n",
                d.getName(), d.getCountry(), d.getSize().getLabel()
        ));
    }

    public Optional<Developer> selectDeveloper() {
        System.out.print("Developer name: ");
        String name = scanner.nextLine().trim();

        Optional<Developer> developer = developerService.findByName(name);

        if (developer.isEmpty()) {
            System.out.println("⚠ Developer '" + name + "' not found!");
        }

        return developer;
    }

    private DeveloperSize selectDeveloperSize() {
        System.out.println("Developer size:");
        System.out.println("  1 - Indie");
        System.out.println("  2 - AA");
        System.out.println("  3 - AAA");
        System.out.print("Choose: ");

        String option = scanner.nextLine().trim();

        return switch (option) {
            case "1" -> DeveloperSize.INDIE;
            case "2" -> DeveloperSize.AA;
            case "3" -> DeveloperSize.AAA;
            default -> {
                System.out.println("⚠ Invalid option!");
                yield null;
            }
        };
    }

    public void deleteDeveloper(){
        System.out.println("\n=== Delete Developer ===");
        listAllDevelopers();

        System.out.print("\nEnter developer name to delete: ");
        String name = scanner.nextLine().trim();

        Optional<Developer> developer = developerService.findByName(name);

        if (developer.isEmpty()) {
            System.out.println("⚠ Developer '" + name + "' not found!");
            return;
        }

        System.out.print("⚠ Are you sure you want to delete '" + name + "'? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            developerService.deleteById(developer.get().getId());
            System.out.println("✓ Developer '" + name + "' deleted successfully!");
        } else {
            System.out.println("Operation cancelled.");
        }
    }
}
