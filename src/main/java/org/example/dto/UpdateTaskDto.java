package org.example.dto;

import lombok.Builder;
import org.example.entity.Status;
import org.example.utils.FieldWrapper;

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
        FieldWrapper<String> name,
        FieldWrapper<String> description,
        FieldWrapper<LocalDate> expiryDate,
        FieldWrapper<Status> status
) {};
