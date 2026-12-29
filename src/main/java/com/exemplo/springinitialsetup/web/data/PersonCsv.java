package com.exemplo.springinitialsetup.web.data;

import com.exemplo.springinitialsetup.core.model.Person;

public record PersonCsv(String name, String email) {

    public static PersonCsv from(Person person) {
        return new PersonCsv(person.getName(), person.getEmail());
    }
}
