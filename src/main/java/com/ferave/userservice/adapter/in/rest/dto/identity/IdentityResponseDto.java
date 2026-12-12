package com.ferave.userservice.adapter.in.rest.dto.identity;

public record IdentityResponseDto(

    String id,
    
    String username, 
    
    String email,

    boolean enabled
) {

}
