package com.exemplo.springinitialsetup.core.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    
    private String email;

    private int counter = 0;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "person_id")
    private List<Phone> phones;

    public Person() {}

    public Person(String name, String email, int counter, List<Phone> phones) {
        this.name = name;
        this.email = email;
        this.counter = counter;
        this.phones = phones;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
    
    public int getCounter() {
        return counter;
    }

    public List<Phone> getPhones() {
        return phones;
    }
}
