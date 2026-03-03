package com.kmdb.kmdb.services;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kmdb.kmdb.entities.Actor;
import com.kmdb.kmdb.entities.Genre;
import com.kmdb.kmdb.entities.Movie;
import com.kmdb.kmdb.exceptionhandling.BadRequestException;
import com.kmdb.kmdb.exceptionhandling.ResourceNotFoundException;
import com.kmdb.kmdb.repository.ActorRepository;
import com.kmdb.kmdb.repository.GenreRepository;
import com.kmdb.kmdb.repository.MovieRepository;

// @Service is a layer of your application responsible for carrying out business logic 
//and encapsulating the application's functionality.
@Service
public class MovieService extends BaseService<Movie, Long> {


    //DEPENDENCY INJECTION
    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;
    private final GenreRepository genreRepository;

    //MOVIE SERVICE CONSTRUCTOR
    public MovieService(MovieRepository movieRepository, ActorRepository actorRepository, GenreRepository genreRepository) {
        super(movieRepository);
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
        this.genreRepository = genreRepository;
    }
    
    //GET MOVIES WITH PAGES
    public Page<Movie> getMovies(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return movieRepository.findAll(pageable);
    }

    //FILTER MOVIES BY GENRE ID
    public List<Movie> findMoviesByGenresId(Long genreId) {
        return movieRepository.findByGenresId(genreId);
    }

    //FILTER MOVIES BY ACTOR ID
    public List<Movie> findMoviesByActorsId(Long actorId) {
        return movieRepository.findByActorsId(actorId);
    }

    //FILTER MOVIES BY TITLE CONTAINING case-insensitive
    public List<Movie> findBytitleContainingIgnoreCase(String name) {
        return movieRepository.findBytitleContainingIgnoreCase(name);
    }

    //FILTER MOVIES BY RELEASE YEAR
    public List<Movie> findByReleaseYear(int releaseYear) {
        return movieRepository.findByReleaseYear(releaseYear);
    }

    //MOVIES POST REQUEST
    public Movie createMovie(Map<String, Object> movie) {
        //VARIABLES
        Integer releaseYear = 0;
        Integer duration = 0;
        String title = (String) movie.get("title");
        //CHECK FOR RELEASE YEAR
        if(movie.containsKey("releaseYear")) {
            releaseYear = (int) movie.get("releaseYear");
        }
        //CHECK FOR DURATION
        if(movie.containsKey("duration")) {
            duration = (int) movie.get("duration");
        }

        //REQUEST Ids LISTS
        List<Integer> actorIds = (List<Integer>) movie.get("actorIds");
        List<Integer> genreIds = (List<Integer>) movie.get("genreIds");

        //SETS FOR MOVIES AND GENRES
        Set<Actor> actors = new HashSet<>();
        Set<Genre> genres = new HashSet<>();

        //FIND available ACTORS
        if(actorIds != null) { //&& actorIds.size() > 0
            //CHECK IF Actors EXIST
            for (Integer actorId : actorIds) {
                actorRepository.findById(Long.valueOf(actorId)).orElseThrow(() -> new ResourceNotFoundException("Actor not found with ID: " + actorId));
            }

            //FIND ACTORS
            actors = new HashSet<>(actorRepository.findAllById(
                actorIds.stream().map(Long::valueOf).toList()
            ));
        }
        
        //FIND available GENRES
        if(genreIds != null) { //&& genreIds.size() > 0

            //CHECK IF Genres EXIST
            for (Integer genreId : genreIds) {
                genreRepository.findById(Long.valueOf(genreId)).orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + genreId));
            }

            //FIND GENRES
            genres = new HashSet<>(genreRepository.findAllById(
                    genreIds.stream().map(Long::valueOf).toList()
            ));
        }
        
        //CHECK FOR DUPLICATE MOVIE (title + releaseYear)
        if(title != null && !title.trim().isEmpty()) {
            Optional<Movie> existingMovie = movieRepository.findByTitleIgnoreCaseAndReleaseYear(title, releaseYear);
            if(existingMovie.isPresent()) {
                throw new BadRequestException("Movie with title '" + title + "' and release year " + releaseYear + " already exists");
            }
        }
        
        //NEW MOVIE
        Movie movieSave = new Movie(title, releaseYear, duration, actors, genres);
        //SAVE MOVIE
        return movieRepository.save(movieSave);
    }

    //PATCH MOVIES
    public Movie updateMovie(Long id, Map<String, Object> entity) {
        //FIND CHECK
        Optional<Movie> movie = findById(id);
        if(!movie.isPresent()) {
            throw new ResourceNotFoundException("Movie with id " + id + " is not found.");
        }
        //VARIABLES
        Integer releaseYear = 0;
        Integer duration = 0;
        //TRY GET TITLE
        String newTitle = movie.get().getTitle();
        if(entity.containsKey("title")) {
            newTitle = (String) entity.get("title");
            movie.get().setTitle(newTitle);
        }
        //TRY GET RELEASE YEAR
        int newReleaseYear = movie.get().getReleaseYear();
        if(entity.containsKey("releaseYear")) {
            newReleaseYear = (int) entity.get("releaseYear");
            movie.get().setReleaseYear(newReleaseYear);
        }
        
        //CHECK FOR DUPLICATE MOVIE (title + releaseYear)
        // excluding current movie
        if(newTitle != null && !newTitle.trim().isEmpty()) {
            Optional<Movie> existingMovie = movieRepository.findByTitleIgnoreCaseAndReleaseYear(newTitle, newReleaseYear);
            if(existingMovie.isPresent() && !existingMovie.get().getId().equals(id)) {
                throw new BadRequestException("Movie with title '" + newTitle + "' and release year " + newReleaseYear + " already exists");
            }
        }
        //TRY GET DURATION
        if(entity.containsKey("duration")) {
            duration = (int) entity.get("duration");
            movie.get().setDuration(duration);
        }

        //REQUEST Ids LISTS
        List<Integer> actorIds = (List<Integer>) entity.get("actorIds");
        List<Integer> genreIds = (List<Integer>) entity.get("genreIds");

        if(actorIds != null) { //&& actorIds.size() > 0
            //Remove current movie actors
            for (Actor actor : new HashSet<>(movie.get().getActors())) {
                actor.getMovies().remove(movie.get());
            }
            movie.get().getActors().clear();

            //CHECK IF Actors EXIST
            for (Integer actorId : actorIds) {
                actorRepository.findById(Long.valueOf(actorId)).orElseThrow(() -> new ResourceNotFoundException("Actor not found with ID: " + actorId));
            }

            //FIND REQUEST Actors AND ADD
            Set<Actor> newActors = new HashSet<>(actorRepository.findAllById(
                actorIds.stream().map(Long::valueOf).toList()
            ));

            // Add current movie to new actors
            for (Actor actor : newActors) {
                actor.getMovies().add(movie.get()); // reverse relationship
            }
            //set current movie actors
            movie.get().setActors(newActors); // owning side
        }
        
        if(genreIds != null) { // && genreIds.size() > 0
            Set<Genre> newGenres = new HashSet<>();
            //CLEAR ALL ACTORS FIRST
            movie.get().getGenres().clear();
            //CHECK IF GENRES EXIST
            for (Integer genreId : genreIds) {
                genreRepository.findById(Long.valueOf(genreId)).orElseThrow(() -> new ResourceNotFoundException("Genre not found with ID: " + genreId));
            }
            //FIND REQUEST GENRES AND ADD
            newGenres = new HashSet<>(genreRepository.findAllById(
                    genreIds.stream().map(Long::valueOf).toList()
            ));
            //SET MOVIE GENRES
            movie.get().setGenres(newGenres);
        }
        return movieRepository.save(movie.get());
    }

    //DELETE MOVIE
    public void deleteMovie(Long id, boolean force) {
        //FIND CHECK
        Optional<Movie> movie = findById(id);
        if (!movie.isPresent()) {
            throw new ResourceNotFoundException("Movie with id " + id + " is not found.");
        }
        //CHECK IF MOVIE HAS ACTORS OR GENRES
        if(force == false && (movie.get().getActors().size() > 0 || movie.get().getGenres().size() > 0)) {
            throw new BadRequestException("Cannot delete movie '" + movie.get().getTitle() + "' because it has associated actors or genres");
        }
        //IF FORCE IS TRUE AND IT HAS ACTORS OR GENRES
        if(force && (!movie.get().getActors().isEmpty() || !movie.get().getGenres().isEmpty())) {
            //REMOVE CURRENT ACTORS FROM MOVIE
            for (Actor actor : movie.get().getActors()) {
                actor.getMovies().remove(movie.get());
            }
            //REMOVE CURRENT GENRES FROM MOVIE
            for (Genre genre : movie.get().getGenres()) {
                genre.getMovies().remove(movie.get());
            }
        }
        //DELETE MOVIE
        repository.delete(movie.get());
    }

}
