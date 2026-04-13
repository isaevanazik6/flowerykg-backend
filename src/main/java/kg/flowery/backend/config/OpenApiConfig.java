package kg.flowery.backend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI floweryOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Flowery KG API")
                        .description("Базовый backend API для витрины цветочного магазина")
                        .version("v1"));
    }
}
