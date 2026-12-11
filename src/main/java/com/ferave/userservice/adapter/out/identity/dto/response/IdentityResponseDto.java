package com.ferave.userservice.adapter.out.identity.dto.response;

public record IdentityResponseDto(

    String id,
    
    String username, 
    
    String email,

    boolean enabled
) {

}
