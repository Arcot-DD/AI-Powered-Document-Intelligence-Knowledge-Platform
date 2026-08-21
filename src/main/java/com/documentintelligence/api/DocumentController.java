package com.documentintelligence.api;

import com.documentintelligence.domain.Document;
import com.documentintelligence.service.DocumentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users/{userId}/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Document create(@PathVariable UUID userId, @Valid @RequestBody CreateDocumentRequest request) {
        return documentService.create(userId, request);
    }

    @GetMapping
    public List<Document> findByUser(@PathVariable UUID userId) {
        return documentService.findByUserId(userId);
    }

    @GetMapping("/{documentId}")
    public Document findById(@PathVariable UUID userId, @PathVariable UUID documentId) {
        return documentService.findById(userId, documentId);
    }

    @DeleteMapping("/{documentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID userId, @PathVariable UUID documentId) {
        documentService.delete(userId, documentId);
    }
}
