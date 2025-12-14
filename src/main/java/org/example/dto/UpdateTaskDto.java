package org.example.dto;

import lombok.Builder;
import org.example.entity.Status;

import java.time.LocalDate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
@Builder
public record UpdateTaskDto(
        Long id,
        String name,
        String description,
        LocalDate expiryDate,
        Status status
) {};
