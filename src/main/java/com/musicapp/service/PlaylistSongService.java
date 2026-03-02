package com.musicapp.service;

import com.musicapp.dto.playlist.AddSongToPlaylistDto;
import com.musicapp.dto.playlist.PlaylistResponseDto;
import com.musicapp.exception.ResourceNotFoundException;
import com.musicapp.model.Playlist;
import com.musicapp.model.PlaylistSong;
import com.musicapp.model.Song;
import com.musicapp.repository.PlaylistRepository;
import com.musicapp.repository.PlaylistSongRepository;
import com.musicapp.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PlaylistSongService {

    private final PlaylistRepository playlistRepository;
    private final SongRepository songRepository;
    private final PlaylistService playlistService;
    private final PlaylistSongRepository playlistSongRepository;

    @Transactional
    public PlaylistResponseDto addSongToPlaylist (AddSongToPlaylistDto addSongToPlaylistDto, Long PlaylistId){
        //Ahora lo arreglamos
        Playlist playlist = playlistRepository.findById(PlaylistId).orElseThrow(() -> new ResourceNotFoundException("Song", PlaylistId));
        Song song = songRepository.findById(addSongToPlaylistDto.getSongId()).orElseThrow(() -> new ResourceNotFoundException("Song", addSongToPlaylistDto.getSongId()));

        PlaylistSong playlistSong1 = new PlaylistSong();
        playlistSong1.setPlaylist(playlist);
        playlistSong1.setSong(song);

        playlistSongRepository.save(playlistSong1);

        return playlistService.getPlaylistsById(PlaylistId);
    }

    public PlaylistResponseDto removeSongFromPlaylist (Long playlistId, Long songId){
        PlaylistSong playlistSong = playlistSongRepository.findByPlaylistIdAndSongId(playlistId, songId).orElseThrow(() -> new ResourceNotFoundException("PlaylistSong", songId));
        playlistSongRepository.delete(playlistSong);

        return playlistService.getPlaylistsById(playlistId);

    }

}
