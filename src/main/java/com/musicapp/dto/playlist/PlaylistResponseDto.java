package com.musicapp.dto.playlist;

import com.musicapp.dto.song.SongResponseDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PlaylistResponseDto {
    private Long id;
    private String name;
    private List<SongResponseDto> songs;
}
