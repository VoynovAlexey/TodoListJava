package org.example.exception;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public class UnableToFindTaskException extends TaskException {

    public UnableToFindTaskException() {
        super("expected to get taskd id");
    }

}
