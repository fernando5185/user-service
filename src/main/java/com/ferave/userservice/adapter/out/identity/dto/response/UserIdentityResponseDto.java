package com.ferave.userservice.adapter.out.identity.dto.response;

public record UserIdentityResponseDto(

    String keycloakId,
    
    String username, 
    
    String email,

    boolean enabled
) {

}
