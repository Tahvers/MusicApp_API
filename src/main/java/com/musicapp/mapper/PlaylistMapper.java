package com.musicapp.mapper;

import com.musicapp.dto.playlist.PlaylistResponseDto;
import com.musicapp.dto.song.SongResponseDto;
import com.musicapp.model.Playlist;
import com.musicapp.model.PlaylistSong;
import com.musicapp.model.Song;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PlaylistMapper {

    private final SongMapper songMapper;

    public PlaylistResponseDto toDto (Playlist playlist){
        PlaylistResponseDto playlistResponseDto = new PlaylistResponseDto();

        playlistResponseDto.setId(playlist.getId());
        playlistResponseDto.setName(playlist.getName());

        // Aqui se consigue la canción dentro de Playlist, para ello:
        // 1. Se crea una lista con las canciones de la Playlist
        // 2. Se crea una lista de SongResponse VACÍA
        // 3. Se recorre la primera lista y se sacan los datos de las canciones y se añaden a la lista vacia de SongResponse, fuera se hace el setSong
        List<PlaylistSong> playlistSongs =  playlist.getPlaylistSongs();
        List<SongResponseDto> songs = new ArrayList<>();

        for (PlaylistSong ps1 : playlistSongs){
            Song song = ps1.getSong();
            SongResponseDto songResponseDto = songMapper.toDto(song);

            songs.add(songResponseDto);
        }

        playlistResponseDto.setSongs(songs);

        return playlistResponseDto;
    }
}
