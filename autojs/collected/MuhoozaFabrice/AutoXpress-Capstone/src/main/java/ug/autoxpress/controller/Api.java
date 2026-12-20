package ug.autoxpress.controller;
import java.util.*;
import ug.autoxpress.service.Business;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataAccessException;
@RestController
// Return data as JSON rather than an HTML page.
@RequestMapping("/api")
// Every endpoint in this class begins with /api.
public class Api {
    private final Business business;
    public Api(Business business) { this.business=business; }
    // Spring supplies our business service through the constructor.
    @GetMapping("/{book}")
    public List<Map<String,Object>> read(@PathVariable String book) {
        return business.list(book);
        // Example: GET /api/customers reads the customer book.
    }
    @PostMapping("/{book}")
    public Map<String,String> write(@PathVariable String book,@RequestBody Map<String,String> data) {
        // RequestBody reads the JSON sent by JavaScript.
        switch(book) {
            case "customers" -> business.customer(data);
            case "imports" -> business.shipment(data);
            case "sales" -> business.sale(data);
            case "payments" -> business.payment(data);
            case "clinic" -> business.clinic(data);
            default -> throw new IllegalArgumentException("Unknown operation");
        }
        return Map.of("message","Record saved successfully");
    }
    @ExceptionHandler({IllegalArgumentException.class,ArithmeticException.class,java.time.DateTimeException.class})
    public ResponseEntity<Map<String,String>> invalid(RuntimeException e) {
        return ResponseEntity.badRequest().body(Map.of("message",Objects.toString(e.getMessage(),"Invalid input")));
        // HTTP 400 tells the browser to show a validation error.
    }
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String,String>> databaseError(DataAccessException e) {
        return ResponseEntity.status(409).body(Map.of("message","Database operation failed. Check record IDs, field lengths and database setup."));
        // Avoid exposing database internals or credentials to the browser.
    }
}
