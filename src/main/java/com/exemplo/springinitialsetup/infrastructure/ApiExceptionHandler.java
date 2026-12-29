package com.exemplo.springinitialsetup.infrastructure;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.exemplo.springinitialsetup.core.domain.PersonNotFoundException;

@RestControllerAdvice
public class ApiExceptionHandler {

    public record FieldMessage(String field, String message) {}

    public record ErrorResponse(int status, List<FieldMessage> errors) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handle(MethodArgumentNotValidException exception) {
        List<FieldMessage> errors = new ArrayList<>();
        for (FieldError fieldError : exception.getFieldErrors()) {
            errors.add(new FieldMessage(fieldError.getField(), fieldError.getDefaultMessage()));
        }
        return new ErrorResponse(400, errors);
    }

    @ExceptionHandler(PersonNotFoundException.class)
    public ResponseEntity<ErrorResponse> handle(PersonNotFoundException exception) {
        // Sempre JSON: o conversor de CSV não consegue escrever a lista de erros
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .contentType(MediaType.APPLICATION_JSON)
                .body(new ErrorResponse(404, List.of(new FieldMessage("id", exception.getMessage()))));
    }

}
