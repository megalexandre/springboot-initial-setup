package com.exemplo.springinitialsetup.core.domain;

public class PersonNotFoundException extends RuntimeException {

    public PersonNotFoundException(Long id) {
        super("Person not found: " + id);
    }
}
