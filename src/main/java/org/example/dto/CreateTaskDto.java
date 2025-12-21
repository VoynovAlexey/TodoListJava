package org.example.dto;

import java.time.LocalDate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public record CreateTaskDto(
        String name,
        String description,
        LocalDate expiryDate
) {};
