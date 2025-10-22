package co.Bookzio;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("My Spring Boot API")
                        .version("1.0.0")
                        .description("API documentation for my Spring Boot project")
                        .contact(new Contact()
                                .name("Adhwik Jagadeesh")
                                .email("adhwik@example.com")
                                .url("https://yourwebsite.com")));
    }
}
