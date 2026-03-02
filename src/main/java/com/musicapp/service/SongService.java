package com.musicapp.service;

import com.musicapp.dto.song.CreateSongRequestDto;
import com.musicapp.dto.song.SongResponseDto;
import com.musicapp.exception.ResourceNotFoundException;
import com.musicapp.mapper.SongMapper;
import com.musicapp.model.Song;
import com.musicapp.repository.SongRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SongService {

    private final SongRepository songRepository;
    private final SongMapper songMapper;

    public SongResponseDto saveSong(CreateSongRequestDto song){
        Song s1 = songMapper.toEntity(song);
        Song saved = songRepository.save(s1);

        return songMapper.toDto(saved);
    }

    public List<SongResponseDto> getAllSongs(){
        List<Song> songs = songRepository.findAll();

        List<SongResponseDto> songsResponse = new ArrayList<>();
        for (Song song : songs){
            songsResponse.add(songMapper.toDto(song));
        }

        return songsResponse;
    }

    public SongResponseDto getSongById(Long id){
        Song song = songRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Song", id));

        return songMapper.toDto(song);
    }

//    public void deleteById(Long id){
//        Optional<Song> optionalSong = songRepository.findById(id);
//
//        if (optionalSong.isEmpty()){
//            throw new RuntimeException("Song not found with id " + id);
//        }
//
//        songRepository.deleteById(id);
//    }

}
