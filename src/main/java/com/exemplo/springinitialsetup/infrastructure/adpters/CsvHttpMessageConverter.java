package com.exemplo.springinitialsetup.infrastructure.adpters;

import java.io.IOException;
import java.util.Collection;

import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;

import tools.jackson.dataformat.csv.CsvMapper;
import tools.jackson.dataformat.csv.CsvSchema;

@Component
public class CsvHttpMessageConverter extends AbstractHttpMessageConverter<Object> {

    public static final String TEXT_CSV_VALUE = "text/csv";
    public static final MediaType TEXT_CSV = MediaType.parseMediaType(TEXT_CSV_VALUE);

    private final CsvMapper mapper = new CsvMapper();

    public CsvHttpMessageConverter() {
        super(TEXT_CSV);
    }

    @Override
    protected boolean supports(Class<?> clazz) {
        return true;
    }

    @Override
    protected boolean canRead(MediaType mediaType) {
        return false;
    }

    @Override
    public boolean canWrite(Class<?> clazz, MediaType mediaType) {
        return mediaType != null && super.canWrite(clazz, mediaType);
    }

    @Override
    protected Object readInternal(Class<?> clazz, HttpInputMessage inputMessage) {
        throw new HttpMessageNotReadableException("Leitura de CSV não suportada", inputMessage);
    }

    @Override
    protected void writeInternal(Object body, HttpOutputMessage outputMessage) throws IOException {
        Class<?> type = body.getClass();
        if (body instanceof Collection<?> items) {
            if (items.isEmpty()) {
                return;
            }
            type = items.iterator().next().getClass();
        }
        CsvSchema schema = mapper.schemaFor(type).withHeader();
        mapper.writer(schema).writeValue(outputMessage.getBody(), body);
    }
}
