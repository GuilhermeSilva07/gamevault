package br.com.gamevault.gamevault.controller;

import br.com.gamevault.gamevault.dto.DeveloperRequestDTO;
import br.com.gamevault.gamevault.dto.DeveloperResponseDTO;
import br.com.gamevault.gamevault.model.Developer;
import br.com.gamevault.gamevault.model.enums.DeveloperSize;
import br.com.gamevault.gamevault.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/developers")
@CrossOrigin(origins = "http://localhost:3000")
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    @GetMapping
    public ResponseEntity<List<DeveloperResponseDTO>> findAll() {
        List<DeveloperResponseDTO> developers = developerService.findAll()
                .stream()
                .map(DeveloperResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(developers);
    }

    @GetMapping("/size/{size}")
    public ResponseEntity<List<DeveloperResponseDTO>> findBySize(@PathVariable String size) {
        try {
            DeveloperSize developerSize = DeveloperSize.valueOf(size.toUpperCase());
            List<DeveloperResponseDTO> developers = developerService.findBySize(developerSize)
                    .stream()
                    .map(DeveloperResponseDTO::fromEntity)
                    .toList();
            return ResponseEntity.ok(developers);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody DeveloperRequestDTO dto) {
        if (developerService.existsByName(dto.name())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Developer '" + dto.name() + "' already exists!");
        }

        try {
            DeveloperSize size = DeveloperSize.valueOf(dto.size().toUpperCase());
            Developer developer = new Developer(dto.name(), dto.country(), size);
            Developer saved = developerService.save(developer);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(DeveloperResponseDTO.fromEntity(saved));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Invalid size: " + dto.size());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        developerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}