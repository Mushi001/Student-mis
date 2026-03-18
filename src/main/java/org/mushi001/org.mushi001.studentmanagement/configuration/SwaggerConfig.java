package org.mushi001.studentmanagement.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student MIS API")
                        .version("1.0")
                        .description("API documentation for Student Mis Project")
                        .contact(new Contact()
                                .name("Henriette")
                                .email("henriette@example.com")
                        )
                );
    }
}
