package com.ferave.userservice.application.identity.service;

import org.springframework.stereotype.Service;

import com.ferave.userservice.application.identity.command.RegisterIdentityCommand;
import com.ferave.userservice.application.identity.port.in.RegisterIdentityUseCase;
import com.ferave.userservice.application.identity.port.out.IdentityProviderPort;
import com.ferave.userservice.application.identity.result.RegisterIdentityResult;
import com.ferave.userservice.domain.identity.Identity;

@Service 
public class RegisterIdentityService implements RegisterIdentityUseCase {

    private final IdentityProviderPort identityProviderPort;

    public RegisterIdentityService(IdentityProviderPort identityProviderPort) {
        this.identityProviderPort = identityProviderPort;
    }

    @Override
    public RegisterIdentityResult registerIdentity(RegisterIdentityCommand command) {
        
        Identity identity = Identity.registerIdentity(
            command.username(),
            command.email()
        );

        Identity savedIdentity = identityProviderPort.saveUserIdentity(identity);

        return new RegisterIdentityResult(
            savedIdentity.getId(),
            savedIdentity.getUsername(),
            savedIdentity.getEmail(),
            savedIdentity.isEnabled()
        );
    }

}
