package org.example.dto;

/**
 * TODO Class Description
 *
 * @author Alexey Voynov
 * @since 13.12.2025
 */
public enum FilterType {
    ASC(1), DESC(-1);

    public final int sign;

    private FilterType(int sign) {
        this.sign = sign;
    }
}
