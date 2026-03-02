package com.musicapp.repository;

import com.musicapp.model.PlaylistSong;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlaylistSongRepository extends JpaRepository<PlaylistSong, Long> {

    Optional<PlaylistSong> findByPlaylistIdAndSongId(Long playlistId, Long songId);

}
