package com.kmdb.kmdb.controllers;

import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kmdb.kmdb.entities.Actor;
import com.kmdb.kmdb.entities.Genre;
import com.kmdb.kmdb.entities.Movie;
import com.kmdb.kmdb.exceptionhandling.ResourceNotFoundException;
import com.kmdb.kmdb.services.ActorService;
import com.kmdb.kmdb.services.GenreService;
import com.kmdb.kmdb.services.MovieService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

//@RestController is a specialized version of @Controller used to create RESTful web services
@RestController
@RequestMapping("/movies")
//@Validated enables validation for both request parameters and path variables in our controllers
@Validated
public class MovieController extends BaseController<Movie, Long> {

    private final MovieService movieService;
    private final ActorService actorService;
    private final GenreService genreService;

    //Movie Controller Constructor
    public MovieController(MovieService movieService, GenreService genreService, ActorService actorService) {
        super(movieService);
        this.movieService = movieService;
        this.genreService = genreService;
        this.actorService = actorService;
    }

    //GET MAPPING FOR GETTING MOVIES WITH PAGES
    @GetMapping(params = "page")
    public ResponseEntity<Page<Movie>> getMovies(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(value = 100, message = "Max Size is 100") int size) {
        
        Page<Movie> movies = movieService.getMovies(page, size);
        return ResponseEntity.ok(movies);
    }

    //POST MAPPING FOR CREATING MOVIE
    @PostMapping()
    public ResponseEntity<Movie> createMovie(@RequestBody Map<String, Object> entity) {
        Movie movie = movieService.createMovie(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(movie);
    }

    //PATCH MAPPING FOR UPDATING MOVIE
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateMovie(@PathVariable Long id, @RequestBody Map<String, Object> entity) {
        return ResponseEntity.ok().body(movieService.updateMovie(id, entity));
    }

    //DELETE MAPPING FOR DELETING MOVIE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        movieService.deleteMovie(id, force);
        return ResponseEntity.noContent().build();
    }

    //GET MAPPING FOR SEARCHING MOVIE BY TITLE
    @GetMapping("/search")
    public ResponseEntity<?> searchMovie(@RequestParam(required = false) String title) {
        return ResponseEntity.ok().body(movieService.findBytitleContainingIgnoreCase(title));
    }

    //GET MAPPING FOR GETTING MOVIE ACTORS
    @GetMapping("/{id}/actors")
    public ResponseEntity<?> getMovieActors(@PathVariable Long id) {
        Optional<Movie> movie = service.findById(id);
        if (!movie.isPresent()) {
             throw new ResourceNotFoundException("Movie with id " + id + " is not found.");
        }
        return ResponseEntity.ok().body(movie.get().getActors());
    }

    //GET MAPPING BY GETTING MOVIES BY GENRE
    @GetMapping(params = "genre")
    public ResponseEntity<?> filterByGenre(@RequestParam(required = false) Long genre) {
        //CHECK IF GENRE ID IS FOUND
        Optional<Genre> genreFound = genreService.findById(genre);
        if(!genreFound.isPresent()) {
            throw new ResourceNotFoundException("Genre with id " + genre + " is not found.");
        }
        return ResponseEntity.ok().body(movieService.findMoviesByGenresId(genre));
    }

    //GET MAPPING FOR FILTERING MOVIES MY YEAR
    @GetMapping(params = "year")
    public ResponseEntity<?> filterByYear(@RequestParam(required = false) Integer year) {
        return ResponseEntity.ok().body(movieService.findByReleaseYear(year));
    }

    //GET MAPPING FOR FILTERING MOVIES BY ACTOR
    @GetMapping(params = "actor")
    public ResponseEntity<?> filterByActor(@RequestParam(required = false) Long actor) {
        //CHECK IF ACTOR ID IS FOUND
        Optional<Actor> actorFound = actorService.findById(actor);
        if(!actorFound.isPresent()) {
            throw new ResourceNotFoundException("Actor with id " + actor + " is not found.");
        }
        return ResponseEntity.ok().body(movieService.findMoviesByActorsId(actor));
    }

}