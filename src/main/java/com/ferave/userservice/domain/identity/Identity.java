package com.ferave.userservice.domain.identity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter 
@Getter 
public class Identity {

    private String id;

    private String username;

    private String email;

    private boolean enabled;

    public static Identity registerIdentity(String username, String email) {
        return new Identity(
            null,
            username,
            email,
            true
        );
    }

}
