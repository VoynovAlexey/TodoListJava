package org.example.dto;

import lombok.Builder;
import org.example.entity.Status;
import org.example.entity.Task;

import java.time.LocalDate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 21.12.2025
 */
@Builder
public record TaskDto(
        Long id,
        String name,
        String description,
        LocalDate expiryDate,
        Status status
) {
    public TaskDto(Task task) {
        this(task.getId(), task.getName(), task.getDescription(), task.getExpiryDate(), task.getStatus());
    }
};