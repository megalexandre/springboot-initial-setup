package com.exemplo.springinitialsetup.infrastructure;

import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;

public class CustomLocalDateTimeDeserializer extends LocalDateTimeDeserializer {

    public CustomLocalDateTimeDeserializer() {
        super(CustomLocalDateTimeSerializer.FORMAT);
    }
}
    