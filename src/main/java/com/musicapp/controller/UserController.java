package com.musicapp.controller;

import com.musicapp.dto.playlist.CreatePlaylistRequestDto;
import com.musicapp.dto.playlist.PlaylistResponseDto;
import com.musicapp.dto.user.CreateUserRequestDto;
import com.musicapp.dto.user.UserResponseDto;
import com.musicapp.service.PlaylistService;
import com.musicapp.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final PlaylistService playlistService;

    @PostMapping("/users")
    public UserResponseDto createUser (@Valid @RequestBody CreateUserRequestDto user){
        return userService.saveUser(user);
    }

    @GetMapping("/users")
    public List<UserResponseDto> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserResponseDto getUserById(@PathVariable Long id){
        return userService.getUserById(id);
    }

    @PostMapping("/users/{id}/playlists")
    public PlaylistResponseDto createPlaylist (@PathVariable Long id, @Valid @RequestBody CreatePlaylistRequestDto createPlaylistRequestDto){
        return playlistService.createPlaylist(id, createPlaylistRequestDto);
    }

    @GetMapping("/users/{id}/playlists")
    public List<PlaylistResponseDto> getPlaylistsByUserId(@PathVariable Long id){
        return playlistService.getPlaylistsByUserId(id);
    }
}
