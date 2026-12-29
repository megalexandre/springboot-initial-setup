package com.exemplo.springinitialsetup.resources.entity;

import com.exemplo.springinitialsetup.core.domain.Phone;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "phone")
public class PhoneEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "must have exactly 11 digits")
    @Pattern(regexp = "\\d{11}", message = "must have exactly 11 digits")
    private String number;

    @Column(name = "is_primary")
    private Boolean primary;

    public String getNumber() {
        return number;
    }

    public void setNumber(String numero) {
        this.number = numero;
    }

    public Boolean getPrimary() {
        return primary;
    }

    public void setPrimary(Boolean primary) {
        this.primary = primary;
    }

    public static Phone of(PhoneEntity entity) {
        Phone phone = new Phone();
        phone.setNumber(entity.getNumber());
        phone.setPrimary(entity.getPrimary());
        return phone;
    }

    public static PhoneEntity from(Phone phone) {
        PhoneEntity entity = new PhoneEntity();
        entity.setNumber(phone.getNumber());
        entity.setPrimary(phone.getPrimary());
        return entity;
    }
}
