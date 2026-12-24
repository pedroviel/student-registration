package dev.viel.studentregistration.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfiguration {

    @Bean
    public OpenAPI defineOpenApi() {
        Contact myContact = new Contact();
        myContact.setName("Pedro Viel");
        myContact.setEmail("pedro@viel.dev");

        Info information = new Info()
                .title("Student Registration")
                .version("1.0")
                .description("A REST API developed as a simple CRUD application, allowing you to create students, assigning their course, and each one has an ID, generated when created.")
                .contact(myContact);

        return new OpenAPI().info(information);
    }
}
