package com.kmdb.kmdb.entities;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;

//@Entity in JPA represents a table in a relational database schema
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = "name"))
public class Genre {

    //ID PRIMARY
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //NAME VARIABLE
    @NotBlank(message = "name is mandatory")
    private String name;

    //DEFAULT GENRE CONSTRUCTOR
    Genre() {}

    //GENRE CONSTRUCTOR
    public Genre(String name) {
        setName(name);
    }

    //MOVIES GENRES MANY TO MANY RELATIONSHIP
    @JsonIgnore
    //@JsonBackReference
    @ManyToMany(mappedBy = "genres")
    private Set<Movie> movies = new HashSet<>();

    /* ------------ SETTERS AND GETTERS ------------ */

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Set<Movie> getMovies() {
        return this.movies;
    }

    public void setMovies(Set<Movie> movies) {
        this.movies = movies;
    }

    public void setName(String name) {
        this.name = name;
    }

}