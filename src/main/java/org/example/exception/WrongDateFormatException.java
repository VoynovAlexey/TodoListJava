package org.example.exception;

import java.time.LocalDate;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 14.12.2025
 */
public class WrongDateFormatException extends TaskException {
    public WrongDateFormatException(String localDate) {
        super("Date format expected to be dd.mm.yyyy but got " + localDate);
    }
}
