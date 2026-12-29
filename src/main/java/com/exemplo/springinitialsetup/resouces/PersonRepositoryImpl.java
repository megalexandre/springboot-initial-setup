package com.exemplo.springinitialsetup.resouces;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.exemplo.springinitialsetup.core.model.Person;
import com.exemplo.springinitialsetup.core.repository.PersonRepository;

@Repository
public class PersonRepositoryImpl implements PersonRepository {

    private final PersonJpaRepository jpa;
    
    public PersonRepositoryImpl(PersonJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Person> findPersonById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public List<Person> findAll() {
        return jpa.findAll();
    }

    @Override
    public Long save(Person person) {
        return jpa.save(person).getId();
    }
}
