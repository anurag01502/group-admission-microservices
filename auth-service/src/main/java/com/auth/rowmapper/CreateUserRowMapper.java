
package com.auth.rowmapper;

import com.auth.dto.CreateAccountRequestDto;
import com.auth.model.User;

public class CreateUserRowMapper {

    public static User toUserModel(CreateAccountRequestDto userRequest) {

        User user = new User();

        user.setEmail(userRequest.getEmail());
        user.setPasswordHash(userRequest.getPassword());
        user.setRole(userRequest.getRole());
        user.setUserName(userRequest.getUserName());

        // Default values are already defined in User entity
        // isVerified = false
        // isActive = true

        return user;
    }
}
