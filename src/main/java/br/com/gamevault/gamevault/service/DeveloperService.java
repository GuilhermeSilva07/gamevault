package br.com.gamevault.gamevault.service;

import br.com.gamevault.gamevault.model.Developer;
import br.com.gamevault.gamevault.model.enums.DeveloperSize;
import br.com.gamevault.gamevault.repository.DeveloperRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DeveloperService {

    private final DeveloperRepository repository;

    public DeveloperService(DeveloperRepository repository){
        this.repository = repository;
    }

    public Developer save(Developer developer){
        return repository.save(developer);
    }

    public List<Developer> findAll(){
        return repository.findAllByOrderByNameAsc();
    }

    public Optional<Developer> findByName(String name){
        return repository.findByNameIgnoreCase(name);
    }

    public List<Developer> findBySize(DeveloperSize size){
        return repository.findBySize(size);
    }

    public boolean existsByName(String name){
        return repository.findByNameIgnoreCase(name).isPresent();
    }

    public void deleteById(Long id) {repository.deleteById(id);}
}
