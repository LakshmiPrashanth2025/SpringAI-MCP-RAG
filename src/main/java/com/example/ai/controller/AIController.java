
package com.example.ai.controller;

import com.example.ai.service.AIChatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AIController {

    private final AIChatService service;

    public AIController(AIChatService service) {
        this.service = service;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam String question) {

        return service.ask(question);
    }
}
