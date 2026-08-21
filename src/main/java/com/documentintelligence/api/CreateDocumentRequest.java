package com.documentintelligence.api;

import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public record CreateDocumentRequest(
        @NotBlank(message = "Document name is required") String name,
        @NotBlank(message = "Document content is required") String content,
        UUID folderId) {
}
