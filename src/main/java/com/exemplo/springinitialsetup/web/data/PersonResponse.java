package com.exemplo.springinitialsetup.web.data;

import java.util.List;

import com.exemplo.springinitialsetup.core.model.Person;
import com.exemplo.springinitialsetup.core.model.Phone;

public record PersonResponse(String name, String email, int counter, List<Phone> phones) {

    public static PersonResponse from(Person person) {
        return new PersonResponse(person.getName(), person.getEmail(), person.getCounter(), person.getPhones());
    }
    
}
