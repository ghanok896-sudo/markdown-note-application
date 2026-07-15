package com.markdown.notes.validation;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import com.markdown.notes.exception.InvalidFileException;

@Component
public class FileValidator {

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    public void validateMarkdownFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
        	throw new InvalidFileException("Only .md files are allowed.");
        }

        String fileName = file.getOriginalFilename();

        if (fileName == null || !fileName.toLowerCase().endsWith(".md")) {
        	throw new InvalidFileException("Please upload a markdown file.");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
        	throw new InvalidFileException("Maximum file size is 5 MB.");
        }
    }
}