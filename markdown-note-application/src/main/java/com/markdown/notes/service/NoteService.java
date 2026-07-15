package com.markdown.notes.service;


import com.markdown.notes.dto.NoteRequest;
import com.markdown.notes.dto.NoteResponse;
import com.markdown.notes.entity.Note;
import com.markdown.notes.exception.NoteNotFoundException;
import com.markdown.notes.repository.NoteRepository;
import com.markdown.notes.util.MarkdownUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.markdown.notes.validation.FileValidator;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final MarkdownUtil markdownUtil;
    private final FileValidator fileValidator;


    public NoteService(NoteRepository noteRepository,
                       MarkdownUtil markdownUtil,
                       FileValidator fileValidator) {
        this.noteRepository = noteRepository;
        this.markdownUtil = markdownUtil;
        this.fileValidator=fileValidator;
    }

    //createNote
    public String createNote(NoteRequest request) {

        Note note = new Note();

        note.setTitle(request.getTitle());
        note.setMarkdownContent(request.getMarkdownContent());

        String html = markdownUtil.convertToHtml(request.getMarkdownContent());

        note.setHtmlContent(html);

        note.setFileName(null);

        noteRepository.save(note);

        return "Note Saved Successfully";
    }

    public List<NoteResponse> getAllNotes() {

        return noteRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

    }
    
     //getNoteById()
    public NoteResponse getNoteById(Long id) {

        Note note = noteRepository.findById(id);

        if (note == null) {
            throw new NoteNotFoundException("Note not found with ID: " + id);
        }
        return convertToResponse(note);
    }

    //updateNote()
    public String updateNote(Long id, NoteRequest request) {

        Note note = noteRepository.findById(id);

        if (note == null) {
            throw new NoteNotFoundException("Note not found with ID: " + id);
        }

        note.setTitle(request.getTitle());

        note.setMarkdownContent(request.getMarkdownContent());

        note.setHtmlContent(
                markdownUtil.convertToHtml(request.getMarkdownContent())
        );

        noteRepository.update(note);

        return "Note Updated Successfully";
    }

    //deleteNote()
    public String deleteNote(Long id) {

        Note note = noteRepository.findById(id);

        if (note == null) {
            throw new NoteNotFoundException("Note not found with ID: " + id);
        }
        
        noteRepository.delete(id);

        return "Note Deleted Successfully";
    }

    public List<NoteResponse> searchNotes(String keyword) {

        return noteRepository.search(keyword)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

    }

    //renderHtml()
    public String renderHtml(Long id) {

        Note note = noteRepository.findById(id);

        if (note == null) {
            throw new NoteNotFoundException("Note not found with ID: " + id);
        }

        return note.getHtmlContent();
    }

    private NoteResponse convertToResponse(Note note) {

        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getMarkdownContent(),
                note.getHtmlContent(),
                note.getFileName(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );

    }
    
    //UploadMarkDownFile
    public String uploadMarkdownFile(MultipartFile file) throws IOException {

        fileValidator.validateMarkdownFile(file);

        String markdownContent =
                new String(file.getBytes(), StandardCharsets.UTF_8);

        String htmlContent =
                markdownUtil.convertToHtml(markdownContent);

        Note note = new Note();

        String fileName = file.getOriginalFilename();

        if (fileName != null && fileName.endsWith(".md")) {
            note.setTitle(fileName.substring(0, fileName.lastIndexOf(".")));
        } else {
            note.setTitle("Untitled");
        }

        note.setMarkdownContent(markdownContent);
        note.setHtmlContent(htmlContent);
        note.setFileName(fileName);

        noteRepository.save(note);

        return "Markdown file uploaded successfully.";
    }
}