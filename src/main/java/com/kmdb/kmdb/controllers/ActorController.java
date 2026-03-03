package com.kmdb.kmdb.controllers;

import java.util.Map;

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
import com.kmdb.kmdb.services.ActorService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

//@RestController is a specialized version of @Controller used to create RESTful web services
@RestController
@RequestMapping(path = "/actors")
//@Validated enables validation for both request parameters and path variables in our controllers
@Validated
public class ActorController extends BaseController<Actor, Long> {

    private final ActorService actorService;

    //Actor Controller Constructor
    public ActorController(ActorService actorService) {
        super(actorService);
        this.actorService = actorService;
    }

    //GET MAPPING FOR GETTING ACTORS WITH PAGES
    @GetMapping(params = "page")
    public ResponseEntity<Page<Actor>> getActors(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(value = 100, message = "Max Size is 100") int size) {
        
        Page<Actor> actors = actorService.getActors(page, size);
        return ResponseEntity.ok(actors);
    }

    //POST MAPPING FOR CREATING ACTOR
    @PostMapping()
    public ResponseEntity<Actor> createActor(@RequestBody Map<String, Object> entity) {
        Actor actor = actorService.createActor(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(actor);
    }

    //PATCH MAPPING FOR UPDATING ACTOR DETAILS
    @PatchMapping("/{id}")
    public ResponseEntity<?> updateActor(@PathVariable Long id, @RequestBody Map<String, Object> entity) {
        return ResponseEntity.ok().body(actorService.updateActor(id, entity));
    }

    //DELETE MAPPING FOR DELETING ACTOR
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteActor(@PathVariable Long id, @RequestParam(defaultValue = "false") boolean force) {
        actorService.deleteActor(id, force);
        return ResponseEntity.noContent().build();
    }

    //GET MAPPING FOR SEARCHING ACTOR BY NAME
    @GetMapping(params = "name")
    public ResponseEntity<?> getAll(@RequestParam String name) {
        return ResponseEntity.ok().body(actorService.findBynameContainingIgnoreCase(name));
    }

}
