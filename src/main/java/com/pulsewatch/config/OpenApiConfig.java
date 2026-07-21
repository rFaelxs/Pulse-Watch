package com.pulsewatch.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI pulseWatchOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PulseWatch API")
                        .description("API REST para monitoramento de saúde de APIs e microsserviços. "
                                + "Gerencie serviços, consulte resultados de checagens e acompanhe a disponibilidade dos seus endpoints.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Rafael")
                                .url("https://github.com/rfaelxs/pulsewatch"))
                        .license(new License()
                                .name("MIT")
                                .url("https://opensource.org/licenses/MIT")));
    }
}
