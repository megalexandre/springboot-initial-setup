package com.exemplo.springinitialsetup.entrypoint.person.out;

import com.exemplo.springinitialsetup.core.domain.Person;

public record PersonCsv(String name, String email) {

    public static PersonCsv from(Person person) {
        return new PersonCsv(person.getName(), person.getEmail());
    }
}
