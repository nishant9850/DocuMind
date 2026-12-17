
package com.documind.controller;

import com.documind.dto.DocumentRequestDto;
import com.documind.entity.Document;
import com.documind.service.DocumentService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    public ResponseEntity<Document> createDocument(
            @RequestBody DocumentRequestDto request) {

        Document savedDocument =
                documentService.createDocument(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedDocument);
    }
}
