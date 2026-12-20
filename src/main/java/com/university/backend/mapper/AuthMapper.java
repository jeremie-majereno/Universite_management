package com.university.backend.mapper;

import com.university.backend.dto.auth.UserResponse;
import com.university.backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AuthMapper {

    public UserResponse toUserResponse(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(),
                user.getRole(), user.getAvatar());
    }
}
