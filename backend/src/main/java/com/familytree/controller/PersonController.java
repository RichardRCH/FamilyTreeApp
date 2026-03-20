package com.familytree.controller;

import com.familytree.model.Person;
import com.familytree.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for Person resources.
 * Base path: /api/persons
 */
@RestController
@RequestMapping("/api/persons")
@CrossOrigin(origins = "http://localhost:3000")
public class PersonController {

    @Autowired
    private PersonService personService;

    /** GET /api/persons — list all persons */
    @GetMapping
    public ResponseEntity<List<Person>> getAll() {
        return ResponseEntity.ok(personService.getAllPersons());
    }

    /** GET /api/persons/tree — full tree (all nodes + parent links) */
    @GetMapping("/tree")
    public ResponseEntity<List<Person>> getFullTree() {
        return ResponseEntity.ok(personService.getFullTree());
    }

    /** GET /api/persons/{id} — get one person */
    @GetMapping("/{id}")
    public ResponseEntity<Person> getById(@PathVariable Long id) {
        Person person = personService.getPersonById(id);
        return person != null ? ResponseEntity.ok(person) : ResponseEntity.notFound().build();
    }

    /** GET /api/persons/{id}/children — get direct children */
    @GetMapping("/{id}/children")
    public ResponseEntity<List<Person>> getChildren(@PathVariable Long id) {
        return ResponseEntity.ok(personService.getChildren(id));
    }

    /** GET /api/persons/{id}/ancestors — full ancestor chain */
    @GetMapping("/{id}/ancestors")
    public ResponseEntity<List<Person>> getAncestors(@PathVariable Long id) {
        return ResponseEntity.ok(personService.getAncestors(id));
    }

    /** POST /api/persons — create a new person */
    @PostMapping
    public ResponseEntity<Long> create(@RequestBody Person person) {
        Long id = personService.createPerson(person);
        return ResponseEntity.status(201).body(id);
    }

    /** PUT /api/persons/{id} — update a person */
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable Long id, @RequestBody Person person) {
        person.setId(id);
        personService.updatePerson(person);
        return ResponseEntity.noContent().build();
    }

    /** DELETE /api/persons/{id} — delete a person */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }
}
