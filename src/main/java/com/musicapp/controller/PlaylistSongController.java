package com.musicapp.controller;

import com.musicapp.dto.playlist.AddSongToPlaylistDto;
import com.musicapp.dto.playlist.PlaylistResponseDto;
import com.musicapp.service.PlaylistSongService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PlaylistSongController {

    private final PlaylistSongService playlistSongService;

    @PostMapping("/playlists/{playlistId}/songs")
    public PlaylistResponseDto addSongToPlaylist (@PathVariable Long playlistId, @Valid @RequestBody AddSongToPlaylistDto addSongToPlaylistDto){
        return playlistSongService.addSongToPlaylist(addSongToPlaylistDto, playlistId);
    }

    @DeleteMapping("/playlists/{playlistId}/songs/{songId}")
    public PlaylistResponseDto deleteSongFromPlaylist (@PathVariable Long playlistId, @PathVariable Long songId){
        return playlistSongService.removeSongFromPlaylist(playlistId, songId);
    }
}
