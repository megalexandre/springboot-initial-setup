package com.exemplo.springinitialsetup.core.domain;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class Phone {

    private Long id;
    @NotNull(message = "must have exactly 11 digits")
    @Pattern(regexp = "\\d{11}", message = "must have exactly 11 digits")
    private String number;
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
}
