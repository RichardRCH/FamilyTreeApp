package com.familytree.dao;

import com.familytree.model.Person;

import java.util.List;

/**
 * Data-access contract for Person.
 * All DB interaction is delegated to Oracle PL/SQL packages via JDBC calls.
 */
public interface PersonDao {

    /** Insert a new person; returns the generated ID. */
    Long insert(Person person);

    /** Update an existing person by ID. */
    void update(Person person);

    /** Delete a person by ID. */
    void delete(Long id);

    /** Find a single person by ID. */
    Person findById(Long id);

    /** Return every person stored in the DB. */
    List<Person> findAll();

    /**
     * Return all direct children of the given person
     * (persons whose fatherId or motherId equals parentId).
     */
    List<Person> findChildren(Long parentId);

    /**
     * Return the complete ancestor chain of a person up to the root,
     * ordered from immediate parents to oldest known ancestor.
     */
    List<Person> findAncestors(Long personId);
}
