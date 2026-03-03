package com.kmdb.kmdb.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.kmdb.kmdb.entities.Actor;

// @Repository is used to manage data persistence and retrieval in a database.
@Repository
public interface ActorRepository extends BaseRepository<Actor, Long> {
    //FIND ACTORS BY NAME case-insensitive
    List<Actor> findBynameContainingIgnoreCase(String name);
    //FIND ACTOR BY NAME case-insensitive (exact match)
    Optional<Actor> findByNameIgnoreCase(String name);
}
