package com.exemplo.springinitialsetup.core.domain;

import java.util.List;

public class Person {

    private Long id;
    private String name;
    private String email;

    private List<Phone> phones;

    public Person() {}

    public Person(String name, String email, List<Phone> phones) {
        this.name = name;
        this.email = email;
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
    
    public List<Phone> getPhones() {
        return phones;
    }
}
