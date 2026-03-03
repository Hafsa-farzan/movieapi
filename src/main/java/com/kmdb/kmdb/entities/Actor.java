package com.kmdb.kmdb.entities;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

//@Entity in JPA represents a table in a relational database schema
@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = "name"))
public class Actor {
    
    //ID PRIMARY
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //NAME VARIABLE
    @NotBlank(message = "name is mandatory")
    private String name;

    //BIRTHDATE VARIABLE
    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    @PastOrPresent(message = "birthDate must not be in the future")
    private LocalDate birthDate;

    //DEFAULT ACTOR CONSTRUCTOR
    public Actor() {}

    //ACTOR CONSTRUCTOR
    public Actor(String name, LocalDate birthDate, Set<Movie> movies) {
        setName(name);
        setBirthDate(birthDate);
        setMovies(movies);
    }

    //MOVIES ACTORS MANY TO MANY RELATIONSHIP
    @JsonIgnore
    //@JsonBackReference
    @ManyToMany(mappedBy = "actors")
    private Set<Movie> movies = new HashSet<>();

    /* ------------ SETTERS AND GETTERS ------------ */

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public LocalDate getBirthDate() {
        return this.birthDate;
    }

    public Set<Movie> getMovies() {
        return this.movies;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setMovies(Set<Movie> movies) {
        this.movies = movies;
    }

}
