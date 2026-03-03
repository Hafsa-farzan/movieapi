package com.kmdb.kmdb.controllers;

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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.kmdb.kmdb.entities.Genre;
import com.kmdb.kmdb.services.GenreService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

//@RestController is a specialized version of @Controller used to create RESTful web services
@RestController
@RequestMapping(path = "/genres")
//@Validated enables validation for both request parameters and path variables in our controllers
@Validated
public class GenreController extends BaseController<Genre, Long> {

    private final GenreService genreService;

    //Genre Controller Constructor
    public GenreController(GenreService genreService) {
        super(genreService);
        this.genreService = genreService;
    }

    //GET MAPPING FOR GETTING GENRES WITH PAGES
    @GetMapping(params = "page")
    public ResponseEntity<Page<Genre>> getGenres(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(value = 100, message = "Max Size is 100") int size) {
        
        Page<Genre> genres = genreService.getGenres(page, size);
        return ResponseEntity.ok(genres);
    }

    //POST MAPPING FOR CREATING GENRE
    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public Genre create(@RequestBody Genre entity) {
        return service.save(entity);
    }

    //PATCH MAPPING FOR UPDATING GENRE
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateGenre(@PathVariable Long id, @RequestBody Genre genre) {
        return ResponseEntity.ok().body(genreService.updateGenre(id, genre));
    }

    //DELETE MAPPING FOR DELETING GENRE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGenre(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        genreService.deleteGenre(id, force);
        return ResponseEntity.noContent().build();
    }

}