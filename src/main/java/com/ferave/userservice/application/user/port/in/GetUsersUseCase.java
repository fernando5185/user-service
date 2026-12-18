package com.ferave.userservice.application.user.port.in;


import com.ferave.userservice.application.user.common.PageQuery;
import com.ferave.userservice.application.user.common.PageResult;
import com.ferave.userservice.application.user.result.UserResult;

public interface GetUsersUseCase {

    PageResult<UserResult> getUsers(PageQuery pageQuery);
}
