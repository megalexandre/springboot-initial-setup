package com.exemplo.springinitialsetup.web.data;

import java.util.List;

import com.exemplo.springinitialsetup.core.model.Person;
import com.exemplo.springinitialsetup.core.model.Phone;

import jakarta.validation.Valid;

public record PersonRequest(String name, String email, @Valid List<Phone> phones) {

    public Person toPerson() {
        return new Person(name, email, 0, phones);
    }
}
