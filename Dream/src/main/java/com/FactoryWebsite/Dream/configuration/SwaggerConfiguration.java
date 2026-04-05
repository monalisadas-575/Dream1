package com.FactoryWebsite.Dream.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfiguration {

    @Bean
    public OpenAPI MySpringBootSwaggerDemo(){
        return new OpenAPI()
                .info(new Info().title("Sample Programme for Factory Website with SpringBoot")
                        .description("It is a demo project to show Swagger configuration with My SpringBoot application "+
                                "where OPEN API Swagger is used to display documentation " +
                                "for exposed APIs"));

    }
}
