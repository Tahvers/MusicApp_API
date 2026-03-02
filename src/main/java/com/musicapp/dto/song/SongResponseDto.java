package com.musicapp.dto.song;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SongResponseDto {
    private Long id;
    private String title;
    private String author;
    private String genre;
}
