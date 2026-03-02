package com.musicapp.service;

import com.musicapp.dto.playlist.CreatePlaylistRequestDto;
import com.musicapp.dto.playlist.PlaylistResponseDto;
import com.musicapp.exception.ResourceNotFoundException;
import com.musicapp.mapper.PlaylistMapper;
import com.musicapp.model.Playlist;
import com.musicapp.model.User;
import com.musicapp.repository.PlaylistRepository;
import com.musicapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final UserRepository userRepository;
    private final PlaylistMapper playlistMapper;

    @Transactional
    public PlaylistResponseDto createPlaylist (Long id, CreatePlaylistRequestDto createPlaylistRequestDto){
        Optional <User> optionalUser = userRepository.findById(id);

        if (optionalUser.isEmpty()){
            throw new RuntimeException("User not found with id " + id);
        }

        User user = optionalUser.get();
        Playlist playlist = new Playlist();

        playlist.setName(createPlaylistRequestDto.getName());
        playlist.setOwner(user);
        playlist.setHidden(true);

        Playlist saved = playlistRepository.save(playlist);

        return playlistMapper.toDto(saved);
    }

    @Transactional
    public PlaylistResponseDto getPlaylistsById(Long id){
        Playlist playlist = playlistRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Playlist", id));

        return playlistMapper.toDto(playlist);
    }

    public List<PlaylistResponseDto> getPlaylistsByUserId(Long id){
        // Buscamos user y sacamos su lista de playlists
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Playlist", id));
        List<Playlist> playlistsList = user.getPlaylists();

        // Se crea lista vacia de PlaylistResponse y se recorre. Por cada caso se añade a la lista lo encontrado tras ser mapeado
        List<PlaylistResponseDto> playlists = new ArrayList<>();
        for (Playlist p1 : playlistsList){
            playlists.add(playlistMapper.toDto(p1));
        }

        return playlists;
    }

    public void deletePlaylistById(Long id){
        Playlist playlist = playlistRepository.findById(id).orElseThrow(() ->new ResourceNotFoundException("Playlist", id));

        playlistRepository.deleteById(id);
    }

}
