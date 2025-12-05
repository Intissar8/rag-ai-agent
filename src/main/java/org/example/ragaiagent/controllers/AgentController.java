package org.example.ragaiagent.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AgentController {
    private ChatClient chatClient;

    public AgentController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @GetMapping("/askAgent")
    public String askAgent(@RequestParam(defaultValue = "Hello") String query) {
        return chatClient.prompt()
                .user(query)
                .call().content();
    }
}
