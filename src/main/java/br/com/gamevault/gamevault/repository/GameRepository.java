package br.com.gamevault.gamevault.repository;

import br.com.gamevault.gamevault.model.Game;
import br.com.gamevault.gamevault.model.enums.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByDeveloperNameIgnoreCase(String developerName);

    List<Game> findByGenre(Genre genre);

    List<Game> findByPlatformIgnoreCase(String platform);

    List<Game> findAllByOrderByTitleAsc();
}
