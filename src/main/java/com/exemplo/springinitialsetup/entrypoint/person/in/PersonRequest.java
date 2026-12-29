package com.exemplo.springinitialsetup.entrypoint.person.in;

import java.util.List;

import com.exemplo.springinitialsetup.core.domain.Person;
import com.exemplo.springinitialsetup.core.domain.Phone;

import jakarta.validation.Valid;

public record PersonRequest(String name, String email, @Valid List<Phone> phones) {

    public Person toPerson() {
        return new Person(name, email, phones);
    }
}
