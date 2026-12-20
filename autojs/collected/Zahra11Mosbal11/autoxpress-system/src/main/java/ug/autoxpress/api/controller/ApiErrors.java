package ug.autoxpress.api.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * The only error handler. When MySQL refuses a change (duplicate SKU, a CHECK that fails, deleting a row that
 * other rows still point to) we answer 409 with the database message instead of a vague 500 error.
 */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> databaseRefusedTheChange(DataIntegrityViolationException e) {
        return Map.of("error", "The database refused this change: " + e.getMostSpecificCause().getMessage());
    }
}
