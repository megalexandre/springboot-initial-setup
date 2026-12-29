package com.exemplo.springinitialsetup.infrastructure;

import java.time.LocalDateTime;
import java.util.TimeZone;

import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import tools.jackson.databind.module.SimpleModule;

@Configuration
public class JacksonConfig {

    @Bean
    public JsonMapperBuilderCustomizer dateTimeCustomizer() {
        return builder -> builder
                .defaultTimeZone(TimeZone.getTimeZone("UTC"))
                .addModule(new SimpleModule("date-time-format")
                    .addSerializer(LocalDateTime.class, new CustomLocalDateTimeSerializer())
                    .addDeserializer(LocalDateTime.class, new CustomLocalDateTimeDeserializer()));
    }

    
}
