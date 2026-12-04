package com.ferave.userservice.adapter.in.rest.identity;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.ferave.userservice.adapter.out.identity.dto.request.UserIdentityRequestDto;
import com.ferave.userservice.adapter.out.identity.dto.response.UserIdentityResponseDto;
import com.ferave.userservice.application.identity.port.in.DeleteIdentityUseCase;
import com.ferave.userservice.application.identity.port.in.FindIdentitiesUseCase;
import com.ferave.userservice.application.identity.port.in.FindIdentityByIdUseCase;
import com.ferave.userservice.application.identity.port.in.RegisterIdentityUseCase;

import jakarta.validation.Valid;

@RestController 
@RequestMapping (path = "/api/v1/identity")
public class IdentityController {

    private final RegisterIdentityUseCase registerIdentityUseCase;
    private final FindIdentitiesUseCase findIdentitiesUseCase;
    private final FindIdentityByIdUseCase findIdentityByIdUseCase;
    private final DeleteIdentityUseCase deleteIdentityUseCase;

    public IdentityController(RegisterIdentityUseCase registerIdentityUseCase, FindIdentitiesUseCase findIdentitiesUseCase, FindIdentityByIdUseCase findIdentityByIdUseCase, DeleteIdentityUseCase deleteIdentityUseCase) {
        this.registerIdentityUseCase = registerIdentityUseCase;
        this.findIdentitiesUseCase = findIdentitiesUseCase;
        this.findIdentityByIdUseCase = findIdentityByIdUseCase;
        this.deleteIdentityUseCase = deleteIdentityUseCase;
    }

    // Save user identity in Keycloak
    @PostMapping (path = "/identity")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<UserIdentityResponseDto> saveUserIdentity(@Valid @RequestBody UserIdentityRequestDto userIdentityRequestDto) {
        UserIdentityResponseDto created = registerIdentityUseCase.registerIdentity(userIdentityRequestDto);

        URI location = ServletUriComponentsBuilder
                            .fromCurrentRequest()
                            .path("/{id}")
                            .buildAndExpand(created.keycloakId())
                            .toUri();

        return ResponseEntity
                .created(location)
                .body(created);

    }

    // Get all user identities from Keycloak
    @GetMapping (path = "/identities")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<List<UserIdentityResponseDto>> findAllUserIdentities() {
        List<UserIdentityResponseDto> findAllIdentities = findIdentitiesUseCase.identities();
        return ResponseEntity
                .ok()
                .body(findAllIdentities);
    }

    // Get user identity by ID from Keycloak
    @GetMapping (path = "/identity/{id}")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<UserIdentityResponseDto> findUserIdentityById(@PathVariable(name = "id") String keycloakId) {
        UserIdentityResponseDto findIdentity = findIdentityByIdUseCase.findIdentityById(keycloakId);
        return ResponseEntity
                .ok()
                .body(findIdentity);
    }

    // Delete user identity by ID from Keycloak
    @DeleteMapping (path = "/identity/{id}")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUserIdentityById(@PathVariable(name = "id") String keycloakId) {
        deleteIdentityUseCase.deleteIdentityById(keycloakId);
        return ResponseEntity
                .noContent()
                .build();
    }
}
