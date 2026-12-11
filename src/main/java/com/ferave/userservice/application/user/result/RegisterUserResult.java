package com.ferave.userservice.application.user.result;

import java.util.UUID;

public record RegisterUserResult(UUID id, String username, String email, boolean enabled) {

}
