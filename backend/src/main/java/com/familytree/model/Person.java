package com.familytree.model;

import java.util.Date;

/**
 * Model representing a person in the family tree.
 * A person may optionally have exactly one father and one mother (also Person records).
 */
public class Person {

    private Long   id;
    private String firstName;
    private String lastName;
    private Long   categoryId;   // FK ? Category.id
    private Date   dateOfBirth;
    private Date   dateOfDeath;  // nullable
    private String country;
    private String city;
    private Long   fatherId;     // FK ? Person.id (nullable)
    private Long   motherId;     // FK ? Person.id (nullable)

    // ?? Constructors ??????????????????????????????????????????????????????????

    public Person() {}

    public Person(Long id, String firstName, String lastName, Long categoryId,
                  Date dateOfBirth, Date dateOfDeath,
                  String country, String city,
                  Long fatherId, Long motherId) {
        this.id         = id;
        this.firstName  = firstName;
        this.lastName   = lastName;
        this.categoryId = categoryId;
        this.dateOfBirth  = dateOfBirth;
        this.dateOfDeath  = dateOfDeath;
        this.country    = country;
        this.city       = city;
        this.fatherId   = fatherId;
        this.motherId   = motherId;
    }

    // ?? Getters & Setters ?????????????????????????????????????????????????????

    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }

    public String getFirstName()                 { return firstName; }
    public void setFirstName(String firstName)   { this.firstName = firstName; }

    public String getLastName()                  { return lastName; }
    public void setLastName(String lastName)     { this.lastName = lastName; }

    public Long getCategoryId()                  { return categoryId; }
    public void setCategoryId(Long categoryId)   { this.categoryId = categoryId; }

    public Date getDateOfBirth()                 { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public Date getDateOfDeath()                 { return dateOfDeath; }
    public void setDateOfDeath(Date dateOfDeath) { this.dateOfDeath = dateOfDeath; }

    public String getCountry()                   { return country; }
    public void setCountry(String country)       { this.country = country; }

    public String getCity()                      { return city; }
    public void setCity(String city)             { this.city = city; }

    public Long getFatherId()                    { return fatherId; }
    public void setFatherId(Long fatherId)       { this.fatherId = fatherId; }

    public Long getMotherId()                    { return motherId; }
    public void setMotherId(Long motherId)       { this.motherId = motherId; }
}
