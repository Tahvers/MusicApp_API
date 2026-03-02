package com.musicapp.service;

import com.musicapp.dto.user.CreateUserRequestDto;
import com.musicapp.dto.user.UserResponseDto;
import com.musicapp.exception.ResourceNotFoundException;
import com.musicapp.mapper.UserMapper;
import com.musicapp.model.User;
import com.musicapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponseDto saveUser(CreateUserRequestDto user){
        User u1 = userMapper.toEntity(user);
        User userSaved = userRepository.save(u1);

        return userMapper.toDto(userSaved);
    }

    public List<UserResponseDto> getAllUsers(){
        List<User> users = userRepository.findAll();

        List<UserResponseDto> userResponse = new ArrayList<>();
        for (User user : users){
            userResponse.add(userMapper.toDto(user));
        }

        return userResponse;
    }

    public UserResponseDto getUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User", id));

        return userMapper.toDto(user);
    }

}
