package com.familytree.service;

import com.familytree.model.Person;

import java.util.List;

/**
 * Business-logic contract for Person operations.
 */
public interface PersonService {

    /** Create a new person and return the assigned ID. */
    Long createPerson(Person person);

    /** Update an existing person's details. */
    void updatePerson(Person person);

    /** Remove a person from the tree. */
    void deletePerson(Long id);

    /** Retrieve a single person by ID. */
    Person getPersonById(Long id);

    /** Retrieve all persons. */
    List<Person> getAllPersons();

    /** Retrieve direct children of a person. */
    List<Person> getChildren(Long parentId);

    /**
     * Build the full ancestor tree for the given person.
     * Returns persons ordered from immediate parents up to the oldest ancestor.
     */
    List<Person> getAncestors(Long personId);

    /**
     * Return the complete family tree as a flat list of all persons,
     * which the frontend will use to build the visual graph.
     */
    List<Person> getFullTree();
}
