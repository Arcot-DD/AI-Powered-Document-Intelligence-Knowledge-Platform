package com.documentintelligence.domain;

import java.time.Instant;
import java.util.UUID;

public record Document(UUID id, UUID userId, UUID folderId, String name, String content, Instant createdAt) {
}
