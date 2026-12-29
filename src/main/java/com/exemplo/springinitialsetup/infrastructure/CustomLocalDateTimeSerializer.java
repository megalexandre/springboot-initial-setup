package com.exemplo.springinitialsetup.infrastructure;

import java.time.format.DateTimeFormatter;

import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;

public class CustomLocalDateTimeSerializer extends LocalDateTimeSerializer {

    public static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    public CustomLocalDateTimeSerializer() {
        super(FORMAT);
    }
}
