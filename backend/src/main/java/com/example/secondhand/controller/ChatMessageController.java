package com.example.secondhand.controller;

import com.example.secondhand.dto.message.ChatMessageResponse;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.ChatMessageService;
import com.example.secondhand.service.JwtService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conversations/{conversationId}/chat-messages")
public class ChatMessageController {

    private final ChatMessageService chatMessageService;
    private final JwtService jwtService;

    public ChatMessageController(ChatMessageService chatMessageService, JwtService jwtService) {
        this.chatMessageService = chatMessageService;
        this.jwtService = jwtService;
    }

    @GetMapping
    public List<ChatMessageResponse> getConversationMessages(@PathVariable Integer conversationId,
                                                             @RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);

        return chatMessageService.getConversationMessages(conversationId, userId);
    }
}
