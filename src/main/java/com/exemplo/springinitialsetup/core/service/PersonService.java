package com.exemplo.springinitialsetup.core.service;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import com.exemplo.springinitialsetup.core.domain.Person;
import com.exemplo.springinitialsetup.core.domain.PersonFilter;
import com.exemplo.springinitialsetup.core.domain.PersonNotFoundException;
import com.exemplo.springinitialsetup.core.repository.PersonRepository;

@Service
public class PersonService {

    private final PersonRepository repository;


    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public Person findById(Long id) {
        return repository.findPersonById(id)
                .orElseThrow(() -> new PersonNotFoundException(id));
    }

    public Long create(Person person) {
        return repository.save(person);
    }

    public List<Person> search(PersonFilter filter) {
        return repository.findAll().stream()
                .filter(p -> matches(p.getName(), filter.name()))
                .filter(p -> matches(p.getEmail(), filter.email()))
                .sorted((a, b) -> a.getName().compareTo(b.getName()))
                .toList();
    }

    private static boolean matches(String value, String criterion) {
        if (criterion == null || criterion.isBlank()) {
            return true;
        }
        return value.toLowerCase(Locale.ROOT).contains(criterion.toLowerCase(Locale.ROOT));
    }
}
