package com.exemplo.springinitialsetup.resouces;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.springinitialsetup.core.model.Person;

public interface PersonJpaRepository extends JpaRepository<Person, Long> {

}
