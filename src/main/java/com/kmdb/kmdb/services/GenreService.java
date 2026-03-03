package com.kmdb.kmdb.services;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kmdb.kmdb.entities.Genre;
import com.kmdb.kmdb.entities.Movie;
import com.kmdb.kmdb.exceptionhandling.BadRequestException;
import com.kmdb.kmdb.exceptionhandling.ResourceNotFoundException;
import com.kmdb.kmdb.repository.GenreRepository;

// @Service is a layer of your application responsible for carrying out business logic 
//and encapsulating the application's functionality.
@Service
public class GenreService extends BaseService<Genre, Long> {

    //DEPENDENCY INJECTION
    private final GenreRepository genreRepository;

    //GENRE SERVICE CONSTRUCTOR
    public GenreService(GenreRepository genreRepository) {
        super(genreRepository);
        this.genreRepository = genreRepository;
    }

    //GET GENRES WITH PAGES
    public Page<Genre> getGenres(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return genreRepository.findAll(pageable);
    }

    //OVERRIDE SAVE TO CHECK FOR DUPLICATES
    @Override
    public Genre save(Genre genre) {
        //CHECK FOR DUPLICATE NAME
        if(genre.getName() != null) {
            Optional<Genre> existingGenre = genreRepository.findByNameIgnoreCase(genre.getName());
            if(existingGenre.isPresent()) {
                throw new BadRequestException("Genre with name '" + genre.getName() + "' already exists");
            }
        }
        return genreRepository.save(genre);
    }
 
    //PATCH GENRE
    public Genre updateGenre(Long id, Genre newGenre) {
        //FIND CHECK
        Optional<Genre> genre = findById(id);
        if(!genre.isPresent()) {
            throw new ResourceNotFoundException("Genre with id " + id + " is not found.");
        }
        //TRY GET NAME
        if (newGenre.getName() != null) {
            //CHECK FOR DUPLICATE NAME (excluding current genre)
            Optional<Genre> existingGenre = genreRepository.findByNameIgnoreCase(newGenre.getName());
            if(existingGenre.isPresent() && !existingGenre.get().getId().equals(id)) {
                throw new BadRequestException("Genre with name '" + newGenre.getName() + "' already exists");
            }
            genre.get().setName(newGenre.getName());
        }
        //SAVE GENRE
        return genreRepository.save(genre.get());
    }
    
    //DELETE GENRE
    public void deleteGenre(Long id, boolean force) {
        //FIND CHECK
        Optional<Genre> genre = findById(id);
        if (!genre.isPresent()) {
            throw new ResourceNotFoundException("Genre with id " + id + " is not found.");
        }
        //CHECK IF Genre HAS MOVIES
        if (!genre.get().getMovies().isEmpty() && force == false) {
            throw new BadRequestException("Cannot delete genre '" + genre.get().getName() + "' because it has " + genre.get().getMovies().size() + " associated movies");
        }
        //IF FORCE IS TRUE AND IT HAS MOVIES
        if(force && !genre.get().getMovies().isEmpty()) {
            //REMOVE CURRENT GENRE FROM MOVIES
            for (Movie movie : genre.get().getMovies()) {
                movie.getGenres().remove(genre.get());
            }
        }
        //DELETE GENRE ITEM
        repository.delete(genre.get());
    }

}