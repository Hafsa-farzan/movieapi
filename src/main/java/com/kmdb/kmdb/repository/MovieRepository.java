package com.kmdb.kmdb.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.kmdb.kmdb.entities.Movie;

// @Repository is used to manage data persistence and retrieval in a database.
@Repository
public interface MovieRepository extends BaseRepository<Movie, Long> {
    //FIND MOVIES BY GENRES ID
    List<Movie> findByGenresId(Long id);
    //FIND MOVIES BY ACOTRS ID
    List<Movie> findByActorsId(Long id);
    //FIND MOVIES BY TITLE case-insensitive
    List<Movie> findBytitleContainingIgnoreCase(String name);
    //FIND MOVIES BY RELEASE YEAR
    List<Movie> findByReleaseYear(int releaseYear);
    //FIND MOVIE BY TITLE AND RELEASE YEAR case-insensitive
    Optional<Movie> findByTitleIgnoreCaseAndReleaseYear(String title, int releaseYear);
}
