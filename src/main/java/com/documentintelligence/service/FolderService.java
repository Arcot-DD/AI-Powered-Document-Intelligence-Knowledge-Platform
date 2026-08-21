package com.documentintelligence.service;

import com.documentintelligence.api.CreateFolderRequest;
import com.documentintelligence.domain.Folder;
import com.documentintelligence.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FolderService {

    private final ConcurrentHashMap<UUID, Folder> folders = new ConcurrentHashMap<>();

    public Folder create(UUID userId, CreateFolderRequest request) {
        Folder folder = new Folder(UUID.randomUUID(), userId, request.name());
        folders.put(folder.id(), folder);
        return folder;
    }

    public List<Folder> findByUserId(UUID userId) {
        return folders.values().stream().filter(folder -> folder.userId().equals(userId)).toList();
    }

    public Folder findById(UUID id) {
        Folder folder = folders.get(id);
        if (folder == null) {
            throw new ResourceNotFoundException("Folder not found: " + id);
        }
        return folder;
    }

    public void delete(UUID id) {
        if (folders.remove(id) == null) {
            throw new ResourceNotFoundException("Folder not found: " + id);
        }
    }

    public void delete(UUID userId, UUID id) {
        Folder folder = findById(id);
        if (!folder.userId().equals(userId)) {
            throw new ResourceNotFoundException("Folder not found: " + id);
        }
        delete(id);
    }
}
