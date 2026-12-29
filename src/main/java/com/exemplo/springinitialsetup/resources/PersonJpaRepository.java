package com.exemplo.springinitialsetup.resources;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exemplo.springinitialsetup.resources.entity.PersonEntity;

public interface PersonJpaRepository extends JpaRepository<PersonEntity, Long> {

}
