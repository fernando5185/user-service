package com.ferave.userservice.application.user.command;

public record UpdateUserCommand(String username, String email, boolean enabled) {

}
