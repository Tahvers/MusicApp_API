package com.musicapp.dto.playlist;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreatePlaylistRequestDto {
    @NotBlank
    private String name;
}
