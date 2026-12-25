package com.medicare.backend.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.medicare.backend.service.BedrockService;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIController {

    private final BedrockService bedrockService;

    public AIController(BedrockService bedrockService) {
        this.bedrockService = bedrockService;
    }

    @PostMapping("/ask")
    public ResponseEntity<Map<String, String>> askAI(
            @RequestBody Map<String, String> request) {

        String question = request.get("question");

        if (question == null || question.trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Please enter a question"));
        }

        String answer = bedrockService.askAI(question);

        return ResponseEntity.ok(
                Map.of("question", question, "answer", answer));
    }
}
