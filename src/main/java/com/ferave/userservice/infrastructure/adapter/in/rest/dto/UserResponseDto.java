package com.ferave.userservice.infrastructure.adapter.in.rest.dto;

import java.util.UUID;

public record UserResponseDto (
    
    UUID id,

    String keycloakId,
    
    String username, 
    
    String email,

    boolean enabled
) {
}