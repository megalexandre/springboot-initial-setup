package com.exemplo.springinitialsetup;

import java.util.List;

import com.exemplo.springinitialsetup.resources.entity.PersonEntity;
import com.exemplo.springinitialsetup.resources.entity.PhoneEntity;

/**
 * Cria pessoas para os testes. Os valores padrão são válidos:
 * cada teste informa só o que importa para ele.
 */
public final class PersonFactory {

    private String name = "Ana Souza";
    private String email = "ana.souza@example.com";
    private List<PhoneEntity> phones = List.of();

    private PersonFactory() {}

    public static PersonFactory person() {
        return new PersonFactory();
    }

    public static PhoneEntity phone(String number, boolean primary) {
        PhoneEntity phone = new PhoneEntity();
        phone.setNumber(number);
        phone.setPrimary(primary);
        return phone;
    }

    public PersonFactory name(String name) {
        this.name = name;
        return this;
    }

    public PersonFactory email(String email) {
        this.email = email;
        return this;
    }

    public PersonFactory phones(PhoneEntity... phones) {
        this.phones = List.of(phones);
        return this;
    }

    public PersonEntity build() {
        return new PersonEntity(name, email, phones);
    }
}
