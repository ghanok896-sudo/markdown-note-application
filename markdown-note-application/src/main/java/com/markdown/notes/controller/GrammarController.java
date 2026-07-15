package com.markdown.notes.controller;

import com.markdown.notes.dto.GrammarRequest;
import com.markdown.notes.dto.GrammarResponse;
import com.markdown.notes.service.GrammarService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/notes")
public class GrammarController {

    private final GrammarService grammarService;

    public GrammarController(GrammarService grammarService) {
        this.grammarService = grammarService;
    }

    @PostMapping("/check-grammar")
    public ResponseEntity<GrammarResponse> checkGrammar(
            @Valid @RequestBody GrammarRequest request)
            throws IOException {

        return ResponseEntity.ok(
                grammarService.checkGrammar(request.getContent())
        );
    }
}