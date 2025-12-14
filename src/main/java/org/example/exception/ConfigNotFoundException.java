package org.example.exception;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 14.12.2025
 */
public class ConfigNotFoundException extends TaskException {
    public ConfigNotFoundException(String fileName) {
        super("Config file %s not found".formatted(fileName));
    }
}
