package com.documentintelligence.api;

import jakarta.validation.constraints.NotBlank;

public record CreateFolderRequest(@NotBlank(message = "Folder name is required") String name) {
}
