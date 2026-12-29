package com.exemplo.springinitialsetup.resources;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.exemplo.springinitialsetup.core.domain.Person;
import com.exemplo.springinitialsetup.core.repository.PersonRepository;
import com.exemplo.springinitialsetup.resources.entity.PersonEntity;

@Repository
public class PersonRepositoryImpl implements PersonRepository {

    private final PersonJpaRepository jpa;
    
    public PersonRepositoryImpl(PersonJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Person> findPersonById(Long id) {
        return jpa.findById(id).map(PersonEntity::of);
    }


    @Override
    public List<Person> findAll() {
        return jpa.findAll().stream().map(PersonEntity::of).toList();
    }

    @Override
    public Long save(Person person) {
        return jpa.save(PersonEntity.from(person)).getId();
    }
}
