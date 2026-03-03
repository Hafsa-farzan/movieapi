package com.kmdb.kmdb.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.kmdb.kmdb.entities.Genre;

// @Repository is used to manage data persistence and retrieval in a database.
@Repository
public interface GenreRepository extends BaseRepository<Genre, Long> {
    //FIND GENRE BY NAME case-insensitive
    Optional<Genre> findByNameIgnoreCase(String name);
}
