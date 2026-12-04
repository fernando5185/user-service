package com.ferave.userservice.application.user.common;

public record PageQuery(
    int page,
    int size,
    String sortBy,
    String direction
) {}
