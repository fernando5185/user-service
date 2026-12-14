package com.ferave.userservice.application.user.result;

import java.util.UUID;

public record UserResult(UUID id, String keycloakId, String username, String email, boolean enabled) {

}
