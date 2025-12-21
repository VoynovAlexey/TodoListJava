package org.example.exception;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public class RequiredTaskParamsException extends TaskException{

    public RequiredTaskParamsException(String fieldName) {
        super("task expected to have %s".formatted(fieldName));
    }

    public RequiredTaskParamsException(String fieldName, String fieldValue) {
        super("task expected %s to be one of required values, but got: %s".formatted(fieldName, fieldValue));
    }
}
