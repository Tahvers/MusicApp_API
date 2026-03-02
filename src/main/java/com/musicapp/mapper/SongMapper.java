package com.musicapp.mapper;

import com.musicapp.dto.song.CreateSongRequestDto;
import com.musicapp.dto.song.SongResponseDto;
import com.musicapp.model.Song;
import org.springframework.stereotype.Component;

@Component
public class SongMapper {

    public Song toEntity (CreateSongRequestDto createSongRequestDto){
        Song entity = new Song();

        entity.setTitle(createSongRequestDto.getTitle());
        entity.setAuthor(createSongRequestDto.getAuthor());
        entity.setGenre(createSongRequestDto.getGenre());

        return entity;
    }

    public SongResponseDto toDto (Song song){
        SongResponseDto songResponseDto = new SongResponseDto();

        songResponseDto.setTitle(song.getTitle());
        songResponseDto.setAuthor(song.getAuthor());
        songResponseDto.setGenre(song.getGenre());
        songResponseDto.setId(song.getId());

        return songResponseDto;
    }
}
