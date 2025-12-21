package org.example.utils;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 21.12.2025
 */
@RequiredArgsConstructor
@Getter
public class FieldWrapper<T> {

    private final T value;

    public static <T> FieldWrapper<T> of(T value) {
        return new FieldWrapper<>(value);
    }

}
