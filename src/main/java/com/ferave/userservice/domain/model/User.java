package com.ferave.userservice.domain.model;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class User {

    private UUID id;

    private String keycloakId;

    private String username;
    
    private String email;

    private boolean enabled = true;
    
}
