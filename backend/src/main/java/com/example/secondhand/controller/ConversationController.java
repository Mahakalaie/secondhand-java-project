package com.example.secondhand.controller;

import com.example.secondhand.dto.conversation.ConversationCreateRequest;
import com.example.secondhand.dto.conversation.ConversationResponse;
import com.example.secondhand.exception.BadTokenException;
import com.example.secondhand.service.ConversationService;
import com.example.secondhand.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conversations")
public class ConversationController {

    private final ConversationService conversationService;
    private final JwtService jwtService;

    public ConversationController(ConversationService conversationService, JwtService jwtService) {
        this.conversationService = conversationService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<ConversationResponse> startConversation(@Valid @RequestBody ConversationCreateRequest request,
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

        ConversationResponse response = conversationService.startConversation(request, userId);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public List<ConversationResponse> getUserConversations(@RequestHeader("Authorization") String authHeader) {

        String cleanHeader = authHeader.trim();

        if (!cleanHeader.toLowerCase().startsWith("bearer ")) {
            throw new BadTokenException("Wrong Authorization header. It must start with Bearer");
        }

        String token = cleanHeader.substring("bearer ".length()).trim();

        if (!jwtService.isTokenValid(token)) {
            throw new BadTokenException("Token is expired or invalid!");
        }

        Integer userId = jwtService.getUserId(token);

        return conversationService.getUserConversations(userId);
    }
}
