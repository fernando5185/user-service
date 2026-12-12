package com.ferave.userservice.adapter.in.rest.dto.user;

import java.util.UUID;

public record UserResponseDto (
    
    UUID id,

    String keycloakId,
    
    String username, 
    
    String email,

    boolean enabled
) {
}