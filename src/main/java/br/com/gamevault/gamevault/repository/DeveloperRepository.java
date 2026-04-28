package br.com.gamevault.gamevault.repository;

import br.com.gamevault.gamevault.model.Developer;
import br.com.gamevault.gamevault.model.enums.DeveloperSize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeveloperRepository extends JpaRepository<Developer, Long> {


    Optional<Developer> findByNameIgnoreCase(String name);

    List<Developer> findBySize(DeveloperSize size);

    List<Developer> findAllByOrderByNameAsc();
}
