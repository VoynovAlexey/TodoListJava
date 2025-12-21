package org.example.dto;

import lombok.Builder;
import org.example.entity.Status;

import java.time.LocalDate;
import java.util.Optional;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
@Builder
public record UpdateTaskDto(
        Long id,
        Optional<String> name,
        Optional<String> description,
        Optional<LocalDate> expiryDate,
        Optional<Status> status
) {};
