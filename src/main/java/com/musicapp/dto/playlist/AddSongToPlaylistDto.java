package com.musicapp.dto.playlist;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddSongToPlaylistDto {
    @NotNull
    @Positive
    private Long songId;
}
