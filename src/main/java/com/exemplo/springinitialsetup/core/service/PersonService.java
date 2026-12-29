package com.exemplo.springinitialsetup.core.service;

import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;

import com.exemplo.springinitialsetup.core.model.Person;
import com.exemplo.springinitialsetup.core.model.PersonFilter;
import com.exemplo.springinitialsetup.core.repository.PersonRepository;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

@Service
public class PersonService {

    private final PersonRepository repository;
    private int counter = 0;

    private final Counter personsCreated;

    public PersonService(PersonRepository repository, MeterRegistry meterRegistry) {
        this.repository = repository;
        this.personsCreated = meterRegistry.counter("persons.created");
    }

    public Person findById(Long id) {
        counter++;

        Person person = repository.findPersonById(id)
                .orElseThrow(() -> new IllegalArgumentException("Person not found: " + id));

        person = new Person(person.getName(), person.getEmail(), counter, person.getPhones());

        return person;
    }

    public Long create(Person person) {
        Long newId = repository.save(person);
        personsCreated.increment();
        return newId;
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
