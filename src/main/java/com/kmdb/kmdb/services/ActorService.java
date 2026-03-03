package com.kmdb.kmdb.services;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
import com.kmdb.kmdb.entities.Movie;
import com.kmdb.kmdb.exceptionhandling.BadRequestException;
import com.kmdb.kmdb.exceptionhandling.ResourceNotFoundException;
import com.kmdb.kmdb.repository.ActorRepository;
import com.kmdb.kmdb.repository.MovieRepository;

// @Service is a layer of your application responsible for carrying out business logic 
//and encapsulating the application's functionality.
@Service
public class ActorService extends BaseService<Actor, Long> {

    //DEPENDENCY INJECTION
    private final ActorRepository actorRepository;
    private final MovieRepository movieRepository;

    //ACTOR SERVICE CONSTRUCTOR
    public ActorService(ActorRepository actorRepository, MovieRepository movieRepository) {
        super(actorRepository);
        this.actorRepository = actorRepository;
        this.movieRepository = movieRepository;
    }
    
    //GET ACTORS WITH PAGES
    public Page<Actor> getActors(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return actorRepository.findAll(pageable);
    }

    //FILTER ACTOR BY NAME case-insensitive
    public List<Actor> findBynameContainingIgnoreCase(String name) {
        return actorRepository.findBynameContainingIgnoreCase(name);
    }

    //OVERRIDE SAVE TO CHECK FOR DUPLICATES
    @Override
    public Actor save(Actor actor) {
        //CHECK FOR DUPLICATE NAME
        if(actor.getName() != null) {
            Optional<Actor> existingActor = actorRepository.findByNameIgnoreCase(actor.getName());
            if(existingActor.isPresent()) {
                throw new BadRequestException("Actor with name '" + actor.getName() + "' already exists");
            }
        }
        return actorRepository.save(actor);
    }

    //CREATE ACTOR POST REQUEST WITHOUT DTO
    public Actor createActor(Map<String, Object> actor) {
        //VARIABLES
        String name = "";
        LocalDate birthDate = null;
        //GET ACTORS NAME
        if(actor.containsKey("name")) {
            name = (String) actor.get("name");
        }
        //GET ACTORS BIRTHDATE
        if(actor.containsKey("birthDate")) {
            String birthDateStr = (String) actor.get("birthDate");
            try {
                birthDate = LocalDate.parse(birthDateStr);
            }catch (DateTimeParseException e) {
                throw new IllegalArgumentException("birthDate must match YYYY-MM-DD (e.g. 2001-01-01)");
            }
        }

        List<Integer> movieIds = (List<Integer>) actor.get("movieIds");
        Set<Movie> movies = new HashSet<>();

        //FIND available MOVIES
        if(movieIds != null) { //&& movieIds.size() > 0

            //CHECK IF Movies EXIST
            for (Integer movieId : movieIds) {
                movieRepository.findById(Long.valueOf(movieId)).orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + movieId));
            }

            //FIND MOVIES
            movies = new HashSet<>(movieRepository.findAllById(
                movieIds.stream().map(Long::valueOf).toList()
            ));
        }
        //CHECK FOR DUPLICATE ACTOR NAME
        if(name != null && !name.trim().isEmpty()) {
            Optional<Actor> existingActor = actorRepository.findByNameIgnoreCase(name);
            if(existingActor.isPresent()) {
                throw new BadRequestException("Actor with name '" + name + "' already exists");
            }
        }

        //ACTOR OBJECT
        Actor actorSaved = new Actor(name, birthDate, movies);

        //ADD ACTOR TO MOVIES
        if(movieIds != null) {
            for(Movie movie : movies) {
                movie.getActors().add(actorSaved);
            }
        }
        //SAVE ACTOR
        return actorRepository.save(actorSaved);
    }

    //ACTORS PATCH REQUEST
    public Actor updateActor(Long id, Map<String, Object> entity) {
        //FIND CHECK
        Optional<Actor> actor = findById(id);
        if(!actor.isPresent()) {
            throw new ResourceNotFoundException("Actor with id " + id + " is not found.");
        }
        //TRY UPDATE NAME
        if(entity.containsKey("name")) {
            String name = (String) entity.get("name");
            //CHECK FOR DUPLICATE NAME (excluding current actor)
            Optional<Actor> existingActor = actorRepository.findByNameIgnoreCase(name);
            if(existingActor.isPresent() && !existingActor.get().getId().equals(id)) {
                throw new BadRequestException("Actor with name '" + name + "' already exists");
            }
            actor.get().setName(name);
        }
        //TRY UPDATE BIRTHDATE
        if(entity.containsKey("birthDate")) {
            String birthDateStr = (String) entity.get("birthDate");
            try{
                LocalDate birthDate = LocalDate.parse(birthDateStr);
                actor.get().setBirthDate(birthDate);
            }catch (DateTimeParseException e) {
                throw new IllegalArgumentException("birthDate must match YYYY-MM-DD (e.g. 2001-01-01)");
            }
        }
        // UPDATE ACTOR MOVIES
        if(entity.containsKey("movieIds")) {
            List<Integer> movieIds = (List<Integer>) entity.get("movieIds");
            //REMOVE CURRENT ACTOR FROM ALL MOVIES
            for (Movie movie : new HashSet<>(actor.get().getMovies())) {
                movie.getActors().remove(actor.get());
            }
            //CLEAR ACTOR MOVIES LIST
            actor.get().getMovies().clear();

            //CHECK IF Movies EXIST
            for (Integer movieId : movieIds) {
                movieRepository.findById(Long.valueOf(movieId)).orElseThrow(() -> new ResourceNotFoundException("Movie not found with ID: " + movieId));
            }

            //FIND MOVIES BY ID's
            Set<Movie> newMovies = new HashSet<>(movieRepository.findAllById(
                movieIds.stream().map(Long::valueOf).toList()
            ));

            //ADD CURRENT ACTOR TO FOUND MOVIES
            for (Movie movie : newMovies) {
                movie.getActors().add(actor.get()); // reverse relationship
            }
            //set current movie actors
            actor.get().setMovies(newMovies); // owning side
        }
        return actorRepository.save(actor.get());
    }

    //ACTORS DELETE
    public void deleteActor(Long id, boolean force) {
        //FIND CHECK
        Optional<Actor> actor = findById(id);
        if (!actor.isPresent()) {
            throw new ResourceNotFoundException("Actor with id " + id + " is not found.");
        }
        //if an actor has cast in movies
        if (!actor.get().getMovies().isEmpty() && force == false) {
            throw new BadRequestException("Unable to delete actor '" + actor.get().getName() + "' as they are associated with " + actor.get().getMovies().size() +" movies");
        }
        if(force && !actor.get().getMovies().isEmpty()) {
            //REMOVE CURRENT ACTOR FROM MOVIES
            for (Movie movie : actor.get().getMovies()) {
                movie.getActors().remove(actor.get());
            }
        }
        //DELETE ACTOR ITEM
        repository.delete(actor.get());
    }

}
