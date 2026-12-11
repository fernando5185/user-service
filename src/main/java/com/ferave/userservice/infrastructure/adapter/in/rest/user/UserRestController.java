package com.ferave.userservice.infrastructure.adapter.in.rest.user;

import java.net.URI;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

import com.ferave.userservice.application.user.port.in.DeleteUserUseCase;
import com.ferave.userservice.application.user.port.in.FindUserUseCase;
import com.ferave.userservice.application.user.port.in.FindUsersUseCase;
import com.ferave.userservice.application.user.port.in.RegisterUserUseCase;
import com.ferave.userservice.application.user.port.in.UpdateUserUseCase;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserRequestDto;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserResponseDto;
import com.ferave.userservice.infrastructure.adapter.in.rest.dto.UserUpdateDto;

import jakarta.validation.Valid;

@RestController 
@RequestMapping (path = "/api/v1/users")
public class UserRestController {

    private final RegisterUserUseCase registerUserUseCase;
    private final FindUsersUseCase findUsersUseCase;
    private final FindUserUseCase findUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;


    public UserRestController(RegisterUserUseCase registerUserUseCase, FindUsersUseCase findUsersUseCase,
            FindUserUseCase findUserUseCase, UpdateUserUseCase updateUserUseCase, DeleteUserUseCase deleteUserUseCase) {
        this.registerUserUseCase = registerUserUseCase;
        this.findUsersUseCase = findUsersUseCase;
        this.findUserUseCase = findUserUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
    }

    // Register user in the database
    @PostMapping 
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDto> save(@Valid @RequestBody UserRequestDto userRequestDto) {
        UserResponseDto created = registerUserUseCase.register(userRequestDto);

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
    public ResponseEntity<Page<UserResponseDto>> findAllUsers(Pageable pageable){
        Page<UserResponseDto> findAll = findUsersUseCase.users(pageable);
        return ResponseEntity
                .ok()
                .body(findAll);
    }

    @GetMapping("/{id}")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDto> findUserById(@PathVariable(name = "id") UUID id) {
        return ResponseEntity.
            ok(findUserUseCase
                .findUserById(id));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponseDto> updateUser(@Valid @RequestBody  UserUpdateDto userUpdateDto, @PathVariable(name = "id") UUID id) {
        UserResponseDto update = updateUserUseCase.updateUser(userUpdateDto, id);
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
