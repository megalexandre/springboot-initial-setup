package com.exemplo.springinitialsetup.entrypoint.person.out;

import java.util.List;

import com.exemplo.springinitialsetup.core.domain.Person;
import com.exemplo.springinitialsetup.core.domain.Phone;


public record PersonResponse(String name, String email, List<Phone> phones) {

    public static PersonResponse from(Person person) {
        return new PersonResponse(person.getName(), person.getEmail(), person.getPhones());
    }
    
}
