package br.com.gamevault.gamevault.controller;

import br.com.gamevault.gamevault.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:3000")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, String>> search(@RequestParam String name) {
        String result = aiService.searchDeveloperInfo(name);
        return ResponseEntity.ok(Map.of("result", result));
    }
}