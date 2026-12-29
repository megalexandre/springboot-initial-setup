package com.exemplo.springinitialsetup.resources.entity;

import java.util.List;

import com.exemplo.springinitialsetup.core.domain.Person;
import com.exemplo.springinitialsetup.core.domain.Phone;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "person")
public class PersonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    
    private String email;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "person_id")
    private List<PhoneEntity> phones;

    public PersonEntity() {}

    public PersonEntity(String name, String email, List<PhoneEntity> phones) {
        this.name = name;
        this.email = email;
        this.phones = phones;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
    

    public List<PhoneEntity> getPhones() {
        return phones;
    }

    public static Person of(PersonEntity person) {
        List<Phone> phones = person.getPhones() == null
                ? null
                : person.getPhones().stream().map(PhoneEntity::of).toList();
        return new Person(person.getName(), person.getEmail(), phones);
    }

    public static PersonEntity from(Person person) {
        List<PhoneEntity> phones = person.getPhones() == null
                ? null
                : person.getPhones().stream().map(PhoneEntity::from).toList();
        return new PersonEntity(person.getName(), person.getEmail(), phones);
    }
}
