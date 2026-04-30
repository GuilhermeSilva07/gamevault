package br.com.gamevault.gamevault;

import br.com.gamevault.gamevault.menu.MainMenu;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GamevaultApplication implements CommandLineRunner {

	private final MainMenu mainMenu;

	public GamevaultApplication(MainMenu mainMenu){
		this.mainMenu = mainMenu;
	}

	public static void main(String[] args) {
		SpringApplication.run(GamevaultApplication.class, args);
	}

	@Override
	public void run(String... args){
		mainMenu.display();
	}

}
