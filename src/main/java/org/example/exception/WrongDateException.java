package org.example.exception;

import java.time.LocalDate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public class WrongDateException extends TaskException {
    public WrongDateException(LocalDate localDate) {
        super("Date excepted to be after today, but got " + localDate);
    }
}
