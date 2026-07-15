package com.markdown.notes.controller;

import com.markdown.notes.dto.NoteRequest;
import com.markdown.notes.dto.NoteResponse;
import com.markdown.notes.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/notes")
public class NoteController {  

    private final NoteService noteService;  

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    public ResponseEntity<String> createNote(
            @Valid @RequestBody NoteRequest request) {

        return ResponseEntity.ok(noteService.createNote(request));
    }

    @GetMapping
    public ResponseEntity<List<NoteResponse>> getAllNotes() {

        return ResponseEntity.ok(noteService.getAllNotes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NoteResponse> getNoteById(@PathVariable Long id) {

        NoteResponse response = noteService.getNoteById(id);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteRequest request) {

        return ResponseEntity.ok(noteService.updateNote(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNote(@PathVariable Long id) {

        return ResponseEntity.ok(noteService.deleteNote(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<NoteResponse>> searchNotes(
            @RequestParam String keyword) {

        return ResponseEntity.ok(noteService.searchNotes(keyword));
    }

    @GetMapping("/{id}/html")
    public ResponseEntity<String> renderHtml(@PathVariable Long id) {

        String html = noteService.renderHtml(id);

        if (html == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(html);
    }
    
    @PostMapping("/upload")
    public ResponseEntity<String> uploadMarkdownFile(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        return ResponseEntity.ok(
                noteService.uploadMarkdownFile(file)
        );
    }

}