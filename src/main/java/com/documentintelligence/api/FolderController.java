package com.documentintelligence.api;

import com.documentintelligence.domain.Folder;
import com.documentintelligence.service.FolderService;
import com.documentintelligence.service.UserService;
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
@RequestMapping("/api/users/{userId}/folders")
public class FolderController {

    private final FolderService folderService;
    private final UserService userService;

    public FolderController(FolderService folderService, UserService userService) {
        this.folderService = folderService;
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Folder create(@PathVariable UUID userId, @Valid @RequestBody CreateFolderRequest request) {
        userService.findById(userId);
        return folderService.create(userId, request);
    }

    @GetMapping
    public List<Folder> findByUser(@PathVariable UUID userId) {
        userService.findById(userId);
        return folderService.findByUserId(userId);
    }

    @DeleteMapping("/{folderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID userId, @PathVariable UUID folderId) {
        userService.findById(userId);
        folderService.delete(userId, folderId);
    }
}
