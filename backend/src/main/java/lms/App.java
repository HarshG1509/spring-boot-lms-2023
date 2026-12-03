package lms;
import org.springframework.boot.*;import org.springframework.boot.autoconfigure.*;import org.springframework.context.annotation.*;import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
@SpringBootApplication @EnableMethodSecurity public class App {public static void main(String[] a){SpringApplication.run(App.class,a);}}
