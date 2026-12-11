package com.ferave.userservice.infrastructure.adapter.in.rest.identity;

import java.net.URI;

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

import com.ferave.userservice.application.identity.port.in.DeleteIdentityUseCase;
import com.ferave.userservice.application.identity.port.in.FindIdentityByIdUseCase;
import com.ferave.userservice.application.identity.port.in.RegisterIdentityUseCase;
import com.ferave.userservice.infrastructure.adapter.out.identity.dto.request.IdentityRequestDto;
import com.ferave.userservice.infrastructure.adapter.out.identity.dto.response.IdentityResponseDto;

import jakarta.validation.Valid;

@RestController 
@RequestMapping (path = "/api/v1/identities")
public class IdentityController {

    private final RegisterIdentityUseCase registerIdentityUseCase;
    private final FindIdentityByIdUseCase findIdentityByIdUseCase;
    private final DeleteIdentityUseCase deleteIdentityUseCase;

    public IdentityController(RegisterIdentityUseCase registerIdentityUseCase,
                              FindIdentityByIdUseCase findIdentityByIdUseCase,
                              DeleteIdentityUseCase deleteIdentityUseCase) {
        this.registerIdentityUseCase = registerIdentityUseCase;
        this.findIdentityByIdUseCase = findIdentityByIdUseCase;
        this.deleteIdentityUseCase = deleteIdentityUseCase;
    }

    // Save user identity in Keycloak
    @PostMapping
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<IdentityResponseDto> saveUserIdentity(@Valid @RequestBody IdentityRequestDto userIdentityRequestDto) {
        IdentityResponseDto created = registerIdentityUseCase.registerIdentity(userIdentityRequestDto);

        URI location = ServletUriComponentsBuilder
                            .fromCurrentRequest()
                            .path("/{id}")
                            .buildAndExpand(created.id())
                            .toUri();

        return ResponseEntity
                .created(location)
                .body(created);

    }

    // Get user identity by ID from Keycloak
    @GetMapping (path = "/{id}")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<IdentityResponseDto> findUserIdentityById(@PathVariable(name = "id") String keycloakId) {
        IdentityResponseDto findIdentity = findIdentityByIdUseCase.getUserIdentityById(keycloakId);
        return ResponseEntity
                .ok()
                .body(findIdentity);
    }

    // Delete user identity by ID from Keycloak
    @DeleteMapping (path = "/{id}")
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteUserIdentityById(@PathVariable(name = "id") String keycloakId) {
        deleteIdentityUseCase.deleteIdentityById(keycloakId);
        return ResponseEntity
                .noContent()
                .build();
    }
}
