package com.kmdb.kmdb.entities;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.validator.constraints.Range;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

//@Entity in JPA represents a table in a relational database schema
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"title", "releaseYear"}))
public class Movie {

    //ID PRIMARY
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //TITLE VARIABLE
    @NotBlank(message = "Title is mandatory")
    private String title;

    //RELEASE YEAR VARIABLE BETWEEN 1900 - 2200
    @NotNull
    @Positive
    @Range(min = 1900, max = 2200)
    private int releaseYear;

    //DURATION VARIABLE BETWEEN 1 - 900 (minutes)
    @NotNull
    @Positive
    @Range(min = 1, max = 900)
    private int duration;

    //DEFAULT MOVIE CONSTRUCTOR
    public Movie() {}

    //MOVIE CONSTRUCTOR
    public Movie(String title, int releaseYear, int duration, Set<Actor> actors, Set<Genre> genres) {
        setTitle(title);
        setReleaseYear(releaseYear);
        setDuration(duration);
        setActors(actors);
        setGenres(genres);
    }

    //MOVIE GENRE MANY TO MANY RELATIONSHIP
    @ManyToMany
    @JoinTable(
        name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    //@NotEmpty
    private Set<Genre> genres = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "movie_actor",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    //@NotEmpty
    private Set<Actor> actors = new HashSet<>();

    /* ------------ SETTERS AND GETTERS ------------ */
    
    public Long getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public int getReleaseYear() {
        return this.releaseYear;
    }

    public int getDuration() {
        return this.duration;
    }

    public Set<Actor> getActors() {
        return this.actors;
    }

    public Set<Genre> getGenres() {
        return this.genres;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    public void setActors(Set<Actor> actors) {
        this.actors = actors;
    }

    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }

}