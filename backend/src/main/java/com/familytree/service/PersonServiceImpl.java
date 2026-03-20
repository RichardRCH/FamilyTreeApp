package com.familytree.service;

import com.familytree.dao.PersonDao;
import com.familytree.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of PersonService.
 * Orchestrates calls to PersonDao and applies business rules.
 */
@Service
public class PersonServiceImpl implements PersonService {

    @Autowired
    private PersonDao personDao;

    @Override
    public Long createPerson(Person person) {
        return personDao.insert(person);
    }

    @Override
    public void updatePerson(Person person) {
        personDao.update(person);
    }

    @Override
    public void deletePerson(Long id) {
        personDao.delete(id);
    }

    @Override
    public Person getPersonById(Long id) {
        return personDao.findById(id);
    }

    @Override
    public List<Person> getAllPersons() {
        return personDao.findAll();
    }

    @Override
    public List<Person> getChildren(Long parentId) {
        return personDao.findChildren(parentId);
    }

    @Override
    public List<Person> getAncestors(Long personId) {
        return personDao.findAncestors(personId);
    }

    @Override
    public List<Person> getFullTree() {
        return personDao.findAll();
    }
}
