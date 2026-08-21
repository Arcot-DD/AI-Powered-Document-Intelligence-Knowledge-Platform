package com.documentintelligence.domain;

import java.util.UUID;

public record Folder(UUID id, UUID userId, String name) {
}
