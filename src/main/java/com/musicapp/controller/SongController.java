package com.musicapp.controller;

import com.musicapp.dto.song.CreateSongRequestDto;
import com.musicapp.dto.song.SongResponseDto;
import com.musicapp.service.SongService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SongController {

    private final SongService songService;

    @PostMapping("/songs")
    public SongResponseDto saveSong(@Valid @RequestBody CreateSongRequestDto song){
        return songService.saveSong(song);
    }

    @GetMapping("/songs")
    public List<SongResponseDto> getAllSongs(){
        return songService.getAllSongs();
    }

    @GetMapping("/songs/{id}")
    public SongResponseDto getSongById(@PathVariable Long id){
        return songService.getSongById(id);
    }

//    @DeleteMapping("/songs/{id}")
//    public ResponseEntity<Void> deleteById(@PathVariable Long id){
//        songService.deleteById(id);
//        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
//    }

}
