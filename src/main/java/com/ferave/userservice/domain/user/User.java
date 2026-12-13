package com.ferave.userservice.domain.user;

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

    public User(String keycloakId, String username, String email) {
        this.keycloakId = keycloakId;
        this.username = username;
        this.email = email;
        this.enabled = true;
    }

    public static User register(String keycloakId, String username, String email) {
        return new User(
            keycloakId,
            username,
            email
        );
    }
}
