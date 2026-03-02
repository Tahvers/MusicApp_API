package com.musicapp.controller;

import com.musicapp.dto.playlist.PlaylistResponseDto;
import com.musicapp.service.PlaylistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PlaylistController {

    private final PlaylistService playlistService;


    @GetMapping("/playlists/{id}")
    public PlaylistResponseDto getPlaylistsById(@PathVariable Long id){
        return playlistService.getPlaylistsById(id);
    }

    @DeleteMapping("/playlists/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        playlistService.deletePlaylistById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
