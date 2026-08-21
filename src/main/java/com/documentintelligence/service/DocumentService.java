package com.documentintelligence.service;

import com.documentintelligence.api.CreateDocumentRequest;
import com.documentintelligence.domain.Document;
import com.documentintelligence.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class DocumentService {

    private final ConcurrentHashMap<UUID, Document> documents = new ConcurrentHashMap<>();
    private final UserService userService;
    private final FolderService folderService;

    public DocumentService(UserService userService, FolderService folderService) {
        this.userService = userService;
        this.folderService = folderService;
    }

    public Document create(UUID userId, CreateDocumentRequest request) {
        userService.findById(userId);
        if (request.folderId() != null) {
            FolderOwnership.verify(folderService.findById(request.folderId()), userId);
        }
        Document document = new Document(UUID.randomUUID(), userId, request.folderId(), request.name(),
                request.content(), Instant.now());
        documents.put(document.id(), document);
        return document;
    }

    public List<Document> findByUserId(UUID userId) {
        userService.findById(userId);
        return documents.values().stream().filter(document -> document.userId().equals(userId)).toList();
    }

    public Document findById(UUID userId, UUID documentId) {
        userService.findById(userId);
        Document document = documents.get(documentId);
        if (document == null || !document.userId().equals(userId)) {
            throw new ResourceNotFoundException("Document not found: " + documentId);
        }
        return document;
    }

    public void delete(UUID userId, UUID documentId) {
        findById(userId, documentId);
        documents.remove(documentId);
    }

    private static final class FolderOwnership {
        private static void verify(com.documentintelligence.domain.Folder folder, UUID userId) {
            if (!folder.userId().equals(userId)) {
                throw new ResourceNotFoundException("Folder not found: " + folder.id());
            }
        }
    }
}
