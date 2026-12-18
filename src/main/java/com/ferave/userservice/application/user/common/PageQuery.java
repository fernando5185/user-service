package com.ferave.userservice.application.user.common;

public record PageQuery(
    int page,
    int size,
    String sortBy,
    String direction
) {
    public PageQuery {
        if (page < 0) {
            throw new IllegalArgumentException(
                "Page must be greater than or equal to zero"
            );
        }

        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException(
                "Size must be between 1 and 100"
            );
        }
    }
}
