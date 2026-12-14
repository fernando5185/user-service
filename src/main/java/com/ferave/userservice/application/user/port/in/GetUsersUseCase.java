package com.ferave.userservice.application.user.port.in;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ferave.userservice.application.user.result.UserResult;

public interface GetUsersUseCase {

    Page<UserResult> getUserById(Pageable pageable);
}
