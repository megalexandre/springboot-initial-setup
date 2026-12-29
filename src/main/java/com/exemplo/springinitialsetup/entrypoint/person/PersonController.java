package com.exemplo.springinitialsetup.entrypoint.person;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.exemplo.springinitialsetup.core.domain.Person;
import com.exemplo.springinitialsetup.core.domain.PersonFilter;
import com.exemplo.springinitialsetup.core.service.PersonService;
import com.exemplo.springinitialsetup.entrypoint.person.in.PersonRequest;
import com.exemplo.springinitialsetup.entrypoint.person.out.PersonCsv;
import com.exemplo.springinitialsetup.entrypoint.person.out.PersonResponse;
import com.exemplo.springinitialsetup.infrastructure.adpters.CsvHttpMessageConverter;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api")
public class PersonController {

    private final PersonService service;

    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping(
        path = "/person/{id}",
        produces = {
            MediaType.APPLICATION_JSON_VALUE,
            MediaType.APPLICATION_XML_VALUE
        }
    )
    public PersonResponse getPerson(@PathVariable Long id) {
        return PersonResponse.from(service.findById(id));
    }

    @GetMapping(
        path = "/person/{id}",
        produces = {
            CsvHttpMessageConverter.TEXT_CSV_VALUE
        }
    )
    public PersonCsv getPersonCsv(@PathVariable Long id) {
        return PersonCsv.from(service.findById(id));
    }

    @PostMapping(path = "/person", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PersonResponse> createPerson(@RequestBody @Valid PersonRequest request,
                                                       UriComponentsBuilder uriBuilder) {
        Person person = request.toPerson();
        Long id = service.create(person);
        URI location = uriBuilder.path("/api/person/{id}").buildAndExpand(id).toUri();

        return ResponseEntity.created(location).body(PersonResponse.from(person));
    }

    @RequestMapping(path = "/person/search", method=RequestMethod.QUERY, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<PersonResponse> getPersonQuery(@RequestBody(required = false) PersonFilter personFilter) {
        if (personFilter == null) {
            personFilter = new PersonFilter(null, null);
        }
        return service.search(personFilter).stream().map(PersonResponse::from).toList();
    }

    @GetMapping()
    public LocalDateTime getExemple() {
        return LocalDateTime.now();
    }

}
