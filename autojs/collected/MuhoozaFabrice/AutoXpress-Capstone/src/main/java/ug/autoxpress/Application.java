package ug.autoxpress;
// All our Java classes live in this package.
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// Imports give us Spring Boot's startup tools.
@SpringBootApplication
// Tells Spring to discover our controller and service and configure the server.
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        // Starts the web server and database configuration.
    }
}
