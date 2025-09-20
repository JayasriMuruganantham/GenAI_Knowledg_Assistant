package com.genai.knowledgeassistant.controller;

import com.genai.knowledgeassistant.service.RAGService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RAGController {

    private final RAGService ragService;

    public RAGController(RAGService ragService) {
        this.ragService = ragService;
    }

    // GET mapping to show the form
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("question", "");
        model.addAttribute("answer", "");
        return "index";
    }

    // POST mapping to handle form submission
    @PostMapping("/ask")
    public String askQuestion(@RequestParam("question") String question, Model model) {
        String answer = ragService.getAnswer(question);
        model.addAttribute("question", question);
        model.addAttribute("answer", answer);
        return "index";
    }
}
