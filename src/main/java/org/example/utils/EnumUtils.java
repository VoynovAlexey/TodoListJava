package org.example.utils;

import java.util.Optional;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 14.12.2025
 */
public class EnumUtils {

    public static <E extends Enum<E>> Optional<E> getValue(Class<E> enumClass, String value) {
        try {
            return Optional.of(Enum.valueOf(enumClass, value.toUpperCase()));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

}
