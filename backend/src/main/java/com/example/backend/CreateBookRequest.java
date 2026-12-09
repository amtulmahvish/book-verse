package com.example.backend;

import jakarta.validation.constraints.*;

public record CreateBookRequest(
        @NotBlank String title,
        String author,
        @Positive Integer totalPages,
        @NotNull Shelf shelf
) {
}