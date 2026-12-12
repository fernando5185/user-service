package com.ferave.userservice.adapter.in.rest.identity;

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

import com.ferave.userservice.adapter.in.rest.dto.identity.IdentityRequestDto;
import com.ferave.userservice.adapter.in.rest.dto.identity.IdentityResponseDto;
import com.ferave.userservice.adapter.in.rest.mapper.IdentityRestMapper;
import com.ferave.userservice.application.identity.command.RegisterIdentityCommand;
import com.ferave.userservice.application.identity.port.in.DeleteIdentityUseCase;
import com.ferave.userservice.application.identity.port.in.FindIdentityByIdUseCase;
import com.ferave.userservice.application.identity.port.in.RegisterIdentityUseCase;
import com.ferave.userservice.application.identity.result.RegisterIdentityResult;

import jakarta.validation.Valid;

@RestController 
@RequestMapping (path = "/api/v1/identities")
public class IdentityController {

    private final RegisterIdentityUseCase registerIdentityUseCase;
    private final FindIdentityByIdUseCase findIdentityByIdUseCase;
    private final DeleteIdentityUseCase deleteIdentityUseCase;
    private final IdentityRestMapper identityRestMapper;

    public IdentityController(RegisterIdentityUseCase registerIdentityUseCase,
                              FindIdentityByIdUseCase findIdentityByIdUseCase,
                              DeleteIdentityUseCase deleteIdentityUseCase,
                              IdentityRestMapper identityRestMapper) {
        this.registerIdentityUseCase = registerIdentityUseCase;
        this.findIdentityByIdUseCase = findIdentityByIdUseCase;
        this.deleteIdentityUseCase = deleteIdentityUseCase;
        this.identityRestMapper = identityRestMapper;
    }

    // Save user identity in Keycloak
    @PostMapping
    @PreAuthorize ("hasRole('ADMIN')")
    public ResponseEntity<IdentityResponseDto> saveUserIdentity(@Valid @RequestBody IdentityRequestDto userIdentityRequestDto) {

        RegisterIdentityCommand command = identityRestMapper.toCommand(userIdentityRequestDto);

        RegisterIdentityResult registerIdentityResult = registerIdentityUseCase.registerIdentity(command);

        IdentityResponseDto created = identityRestMapper.toResponse(registerIdentityResult);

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
