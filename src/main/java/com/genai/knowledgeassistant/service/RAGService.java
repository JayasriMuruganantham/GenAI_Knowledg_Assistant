package com.genai.knowledgeassistant.service;

import com.theokanning.openai.OpenAiService;
import com.theokanning.openai.completion.CompletionRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RAGService {

    private final OpenAiService openAiService;

    // Inject the API key from application.properties
    public RAGService(@Value("${openai.api.key}") String apiKey) {
        if (apiKey == null || apiKey.isEmpty()) {
            throw new RuntimeException("OpenAI API key not set in application.properties!");
        }
        this.openAiService = new OpenAiService(apiKey);
    }

    public String getAnswer(String question) {
        CompletionRequest request = CompletionRequest.builder()
                .model("text-davinci-003")
                .prompt(question)
                .temperature(0.7)
                .maxTokens(200)
                .build();

        return openAiService.createCompletion(request)
                .getChoices()
                .get(0)
                .getText()
                .trim();
    }
}
