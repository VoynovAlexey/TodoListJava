package org.example.exception;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 14.12.2025
 */
public class NoSuchTaskException extends TaskException {
    public NoSuchTaskException(long id) {
        super("No task with id " + id);
    }
}
