package com.documentintelligence.service;

import com.documentintelligence.api.CreateDocumentRequest;
import com.documentintelligence.api.CreateUserRequest;
import com.documentintelligence.domain.Document;
import com.documentintelligence.domain.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DocumentServiceTest {

    private final UserService userService = new UserService();
    private final FolderService folderService = new FolderService();
    private final DocumentService documentService = new DocumentService(userService, folderService);

    @Test
    void createsAndDeletesDocumentForItsOwner() {
        User user = userService.create(new CreateUserRequest("Grace Hopper", "grace@example.com"));
        Document created = documentService.create(user.id(),
                new CreateDocumentRequest("Policy.pdf", "Annual leave is twenty days.", null));

        assertThat(documentService.findByUserId(user.id())).containsExactly(created);

        documentService.delete(user.id(), created.id());

        assertThat(documentService.findByUserId(user.id())).isEmpty();
    }
}
