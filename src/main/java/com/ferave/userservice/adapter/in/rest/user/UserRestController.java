package com.ferave.userservice.adapter.in.rest.user;

import java.net.URI;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.ferave.userservice.adapter.in.rest.dto.user.UserRequestDto;
import com.ferave.userservice.adapter.in.rest.dto.user.UserResponseDto;
import com.ferave.userservice.adapter.in.rest.mapper.UserRestMapper;
import com.ferave.userservice.application.user.command.RegisterUserCommand;
import com.ferave.userservice.application.user.command.UpdateUserCommand;
import com.ferave.userservice.application.user.common.PageQuery;
import com.ferave.userservice.application.user.common.PageResult;
import com.ferave.userservice.application.user.port.in.DeleteUserUseCase;
import com.ferave.userservice.application.user.port.in.GetUserByIdUseCase;
import com.ferave.userservice.application.user.port.in.GetUsersUseCase;
import com.ferave.userservice.application.user.port.in.RegisterUserUseCase;
import com.ferave.userservice.application.user.port.in.UpdateUserUseCase;
import com.ferave.userservice.application.user.result.UserResult;

import jakarta.validation.Valid;

@RestController 
@RequestMapping (path = "/api/v1/users")
public class UserRestController {

    private final RegisterUserUseCase registerUserUseCase;
    private final GetUsersUseCase getUsersUseCase;
    private final GetUserByIdUseCase findUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final UserRestMapper userRestMapper;

    public UserRestController(RegisterUserUseCase registerUserUseCase, GetUsersUseCase getUsersUseCase,
            GetUserByIdUseCase findUserUseCase, UpdateUserUseCase updateUserUseCase,
            DeleteUserUseCase deleteUserUseCase, UserRestMapper userRestMapper) {
        this.registerUserUseCase = registerUserUseCase;
        this.getUsersUseCase = getUsersUseCase;
        this.findUserUseCase = findUserUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.userRestMapper = userRestMapper;
    }

    // Register user in the database
    @PostMapping 
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDto> save(@Valid @RequestBody UserRequestDto userRequestDto) {

        RegisterUserCommand command = userRestMapper.toCommand(userRequestDto);

        UserResult registerUserResult = registerUserUseCase.register(command);

        UserResponseDto created = userRestMapper.toResponse(registerUserResult);

        URI location = ServletUriComponentsBuilder
                            .fromCurrentRequest()
                            .path("/{id}")
                            .buildAndExpand(created.id())
                            .toUri();

        return ResponseEntity
                .created(location)
                .body(created);
    }

    @GetMapping
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<PageResult<UserResult>> findAllUsers(@Valid PageQuery pageQuery){
        PageResult<UserResult> findAll = getUsersUseCase.getUsers(pageQuery);
        return ResponseEntity
                .ok()
                .body(findAll);
    }

    @GetMapping("/{id}")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<UserResult> findUserById(@PathVariable(name = "id") UUID id) {
        return ResponseEntity.
            ok(findUserUseCase
                .findUserById(id));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResult> updateUser(
            @Valid @RequestBody UpdateUserCommand updateCommand, 
            @PathVariable(name = "id") UUID id) {
        UserResult update = updateUserUseCase.updateUser(id, updateCommand);
        return ResponseEntity
                .ok()
                .body(update);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUser(@PathVariable(name = "id") UUID id) {
        deleteUserUseCase.deleteUserById(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}
