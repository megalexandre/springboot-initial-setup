package com.exemplo.springinitialsetup.core.repository;

import java.util.List;
import java.util.Optional;

import com.exemplo.springinitialsetup.core.domain.Person;

public interface PersonRepository {

    Optional<Person> findPersonById(Long id);

    List<Person> findAll();

    Long save(Person person);
}
