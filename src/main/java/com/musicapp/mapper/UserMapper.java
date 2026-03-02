package com.musicapp.mapper;

import com.musicapp.dto.user.CreateUserRequestDto;
import com.musicapp.dto.user.UserResponseDto;
import com.musicapp.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(CreateUserRequestDto createUserRequestDto){
        User user = new User();

        user.setName(createUserRequestDto.getName());
        user.setEmail(createUserRequestDto.getEmail());

        return user;
    }

    public UserResponseDto toDto (User user){
        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setName(user.getName());
        userResponseDto.setEmail(user.getEmail());
        userResponseDto.setId(user.getId());

        return userResponseDto;
    }
}
