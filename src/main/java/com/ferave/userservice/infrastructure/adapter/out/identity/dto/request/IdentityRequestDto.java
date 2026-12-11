package com.ferave.userservice.infrastructure.adapter.out.identity.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record IdentityRequestDto(

    @NotBlank
    @Pattern (
        regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑüÜ ]+$",
        message = "The name must have a valid format"
    )
    @Size (max = 120)
    String username, 
    
    @Email 
    @NotBlank
    @Size (max = 250)
    String email
) {

}
