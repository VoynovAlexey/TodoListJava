package org.example.dto;

import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

import java.util.List;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 14.12.2025
 */
public record Page<T>(
        int pageNumber,
        List<T> value
) {}
