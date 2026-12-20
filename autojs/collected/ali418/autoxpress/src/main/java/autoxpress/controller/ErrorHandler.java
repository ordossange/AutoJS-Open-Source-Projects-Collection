package autoxpress.controller;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// when any error happen in our controllers, we send the message to the browser
// as json like {"error": "..."} and the page show it to the user
@RestControllerAdvice(basePackages = "autoxpress.controller")
public class ErrorHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handle(Exception e) {
        // go down to the real reason of the error
        Throwable t = e;
        while (t.getCause() != null) {
            t = t.getCause();
        }
        String msg = t.getMessage() == null ? "something went wrong" : t.getMessage();
        return ResponseEntity.badRequest().body(Map.of("error", msg));
    }
}
